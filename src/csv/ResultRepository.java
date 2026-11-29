package csv;

import model.AttemptType;
import model.Grade;
import model.InvalidGradeException;
import model.Module;
import model.ModuleResult;

/**
 * Loads and saves module results from csv/results.csv.
 * Columns: moduleCode, grade, semester, attemptType, academicYear.
 *
 * Needs a ModuleRepository to look up the full Module object
 * from the module code stored in the CSV.
 *
 * @author Hugh
 */
public class ResultRepository extends CsvRepository<ModuleResult> {

    private final ModuleRepository moduleRepo;

    /**
     * @param path       the results CSV file
     * @param moduleRepo used to look up Module objects by code
     */
    public ResultRepository(String path, ModuleRepository moduleRepo) {
        super(path);
        this.moduleRepo = moduleRepo;
    }

    @Override
    protected ModuleResult fromRow(String[] row) {
        Module module = moduleRepo.findById(row[0]);

        Grade grade;
        try {
            grade = Grade.fromText(row[1]);
        } catch (InvalidGradeException e) {
            throw new RuntimeException(e.getMessage());
        }

        int semester = Integer.parseInt(row[2]);
        AttemptType attemptType = AttemptType.valueOf(row[3]);
        String academicYear = row[4];

        return new ModuleResult(module, grade, semester, attemptType, academicYear);
    }

    @Override
    protected String[] toRow(ModuleResult r) {
        return new String[] {
            r.getModule().getCode(),
            r.getGrade().name(),
            String.valueOf(r.getSemester()),
            r.getAttemptType().name(),
            r.getAcademicYear()
        };
    }

    @Override
    protected String getHeader() {
        return "moduleCode,grade,semester,attemptType,academicYear";
    }

    @Override
    protected String getId(ModuleResult r) {
        return r.getModule().getCode() + "_" + r.getAcademicYear();
    }
}
