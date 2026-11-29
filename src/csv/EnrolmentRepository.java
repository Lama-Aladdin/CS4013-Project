package csv;

import model.Enrolment;
import model.Programme;
import model.Student;

/**
 * Loads and saves enrolments from csv/enrolments.csv.
 * Columns: studentId, programmeCode, startYear, yearOfStudy.
 * Students and programmes must already be loaded.
 */
public class EnrolmentRepository extends CsvRepository<Enrolment> {

    private final StudentRepository students;
    private final ProgrammeRepository programmes;

    /**
     * @param path the enrolments CSV file
     * @param students the already-loaded students
     * @param programmes the already-loaded programmes
     */
    public EnrolmentRepository(String path, StudentRepository students, ProgrammeRepository programmes) {
        super(path);
        this.students = students;
        this.programmes = programmes;
    }

    /**
     * Builds an enrolment linking the student to the programme.
     *
     * @param row the values studentId, programmeCode, startYear, yearOfStudy
     * @return the enrolment
     * @throws IllegalStateException if the student or programme doesn't exist
     */
    @Override
    protected Enrolment fromRow(String[] row) {
        Student s = students.findById(row[0]);
        Programme p = programmes.findById(row[1]);
        if (s == null || p == null) {
            throw new IllegalStateException("Unknown student or programme in enrolments.csv: " + row[0] + ", " + row[1]);
        }
        return new Enrolment(s, p, row[2], Integer.parseInt(row[3]));
    }

    /**
     * @param e the enrolment
     * @return the values studentId, programmeCode, startYear, yearOfStudy
     */
    @Override
    protected String[] toRow(Enrolment e) {
        return new String[] {
            e.getStudent().getId(), e.getProgramme().getCode(),
            e.getStartYear(), String.valueOf(e.getYearOfStudy())
        };
    }

    /**
     * @return "studentId,programmeCode,startYear,yearOfStudy"
     */
    @Override
    protected String getHeader() {
        return "studentId,programmeCode,startYear,yearOfStudy";
    }

    /**
     * An enrolment has no single ID, so the student ID and programme code are combined.
     *
     * @param e the enrolment
     * @return the ID, e.g. "24100001-LM121"
     */
    @Override
    protected String getId(Enrolment e) {
        return e.getStudent().getId() + "-" + e.getProgramme().getCode();
    }
}
