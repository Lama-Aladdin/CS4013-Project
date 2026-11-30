package csv;

import java.util.IdentityHashMap;
import java.util.Map;
import model.AttemptType;
import model.Enrolment;
import model.Grade;
import model.InvalidGradeException;
import model.Module;
import model.ModuleResult;
import model.Student;

/**
 * Loads and saves module results from csv/results.csv.
 * Columns: studentId, moduleCode, grade, semester, attemptType, academicYear.
 *
 * Needs a ModuleRepository to look up the full Module object from the
 * module code, and a StudentRepository to attach each result to the
 * student's current enrolment.
 *
 * @author Hugh
 */
public class ResultRepository extends CsvRepository<ModuleResult> {

    private final ModuleRepository moduleRepo;
    private final StudentRepository studentRepo;
    private final Map<ModuleResult, String> studentIds = new IdentityHashMap<>();

    /**
     * @param path        the results CSV file
     * @param moduleRepo  used to look up Module objects by code
     * @param studentRepo used to find the student each result belongs to
     */
    public ResultRepository(String path, ModuleRepository moduleRepo, StudentRepository studentRepo) {
        super(path);
        this.moduleRepo = moduleRepo;
        this.studentRepo = studentRepo;
    }

    /**
     * Adds a new result for a student and attaches it to their current enrolment.
     *
     * @param studentId the student the result belongs to
     * @param r the result to add
     * @throws IllegalArgumentException if the student has no enrolment
     */
    public void addFor(String studentId, ModuleResult r) {
        attach(studentId, r);
        add(r);
    }

    /**
     * Builds a result and attaches it to the student's current enrolment.
     *
     * @param row the values studentId, moduleCode, grade, semester, attemptType, academicYear
     * @return the result
     */
    @Override
    protected ModuleResult fromRow(String[] row) {
        Module module = moduleRepo.findById(row[1]);
        if (module == null) {
            throw new IllegalStateException("Unknown module " + row[1] + " in results.csv");
        }

        Grade grade;
        try {
            grade = Grade.fromText(row[2]);
        } catch (InvalidGradeException e) {
            throw new RuntimeException(e.getMessage());
        }

        int semester = Integer.parseInt(row[3]);
        AttemptType attemptType = AttemptType.valueOf(row[4]);
        String academicYear = row[5];

        ModuleResult r = new ModuleResult(module, grade, semester, attemptType, academicYear);
        attach(row[0], r);
        return r;
    }

    /**
     * Links a result to a student's current enrolment and remembers the student ID for saving.
     */
    private void attach(String studentId, ModuleResult r) {
        Student s = studentRepo.findById(studentId);
        Enrolment e = (s == null) ? null : s.getCurrentEnrolment();
        if (e == null) {
            throw new IllegalArgumentException("Student " + studentId + " has no enrolment");
        }
        e.addResult(r);
        studentIds.put(r, studentId);
    }

    /**
     * @param r the result
     * @return the values studentId, moduleCode, grade, semester, attemptType, academicYear
     */
    @Override
    protected String[] toRow(ModuleResult r) {
        return new String[] {
            studentIds.get(r),
            r.getModule().getCode(),
            r.getGrade().name(),
            String.valueOf(r.getSemester()),
            r.getAttemptType().name(),
            r.getAcademicYear()
        };
    }

    /**
     * @return the header line
     */
    @Override
    protected String getHeader() {
        return "studentId,moduleCode,grade,semester,attemptType,academicYear";
    }

    /**
     * @param r the result
     * @return an ID made from the student, module and academic year
     */
    @Override
    protected String getId(ModuleResult r) {
        return studentIds.get(r) + "_" + r.getModule().getCode() + "_" + r.getAcademicYear();
    }
}
