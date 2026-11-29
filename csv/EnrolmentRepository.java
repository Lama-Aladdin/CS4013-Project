package csv;

import model.Enrolment;
import model.Programme;
import model.Student;

/** Loads and saves enrolments from csv/enrolments.csv. */
public class EnrolmentRepository extends CsvRepository<Enrolment> {

    private final StudentRepository students;
    private final ProgrammeRepository programmes;

    /**
     * @param path the enrolments CSV file
     * @param students already-loaded students
     * @param programmes already-loaded programmes
     */
    public EnrolmentRepository(String path, StudentRepository students, ProgrammeRepository programmes) {
        super(path);
        this.students = students;
        this.programmes = programmes;
    }

    /** Columns: studentId, programmeCode, startYear, yearOfStudy */
    @Override
    protected Enrolment fromRow(String[] row) {
        Student s = students.findById(row[0]);
        Programme p = programmes.findById(row[1]);
        if (s == null || p == null) {
            throw new IllegalStateException("Unknown student or programme in enrolments.csv: " + row[0] + ", " + row[1]);
        }
        return new Enrolment(s, p, row[2], Integer.parseInt(row[3]));   // ← the new constructor
    }

    @Override
    protected String[] toRow(Enrolment e) {
        return new String[] {
            e.getStudent().getId(), e.getProgramme().getCode(),
            e.getStartYear(), String.valueOf(e.getYearOfStudy())
        };
    }

    @Override
    protected String getHeader() {
        return "studentId,programmeCode,startYear,yearOfStudy";
    }

    @Override
    protected String getId(Enrolment e) {
        return e.getStudent().getId() + "-" + e.getProgramme().getCode();   // ← no single ID, so combine two
    }
}
