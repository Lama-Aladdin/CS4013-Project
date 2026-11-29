package csv;

import model.Department;
import model.Faculty;

/**
 * Loads and saves faculty from csv/faculty.csv.
 * Columns: id, name, email, departmentCode.
 * Each faculty member is linked to their department, which must already be loaded.
 */
public class FacultyRepository extends CsvRepository<Faculty> {

    private final DepartmentRepository departments;

    /**
     * @param path the faculty CSV file
     * @param departments the already-loaded departments, used to link each faculty member
     */
    public FacultyRepository(String path, DepartmentRepository departments) {
        super(path);
        this.departments = departments;
    }

    /**
     * Builds a faculty member and adds them to their department's staff.
     *
     * @param row the values id, name, email, departmentCode
     * @return the faculty member
     * @throws IllegalStateException if the department code doesn't exist
     */
    @Override
    protected Faculty fromRow(String[] row) {
        Department d = departments.findById(row[3]);
        if (d == null) {
            throw new IllegalStateException("Unknown department " + row[3] + " in faculty.csv");
        }
        Faculty f = new Faculty(row[0], row[1], row[2], d);
        d.addStaff(f);
        return f;
    }

    /**
     * @param f the faculty member
     * @return the values id, name, email, departmentCode
     */
    @Override
    protected String[] toRow(Faculty f) {
        return new String[] { f.getId(), f.getName(), f.getEmail(), f.getDepartment().getCode() };
    }

    /**
     * @return "id,name,email,departmentCode"
     */
    @Override
    protected String getHeader() {
        return "id,name,email,departmentCode";
    }

    /**
     * @param f the faculty member
     * @return the faculty member's ID
     */
    @Override
    protected String getId(Faculty f) {
        return f.getId();
    }
}
