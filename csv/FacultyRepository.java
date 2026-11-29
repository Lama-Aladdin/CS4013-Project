package csv;

import model.Department;
import model.Faculty;

public class FacultyRepository extends CsvRepository<Faculty> {

    private final DepartmentRepository departments;

    public FacultyRepository(String path, DepartmentRepository departments) {
        super(path);
        this.departments = departments;
    }

    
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

    @Override
    protected String[] toRow(Faculty f) {
        return new String[] { f.getId(), f.getName(), f.getEmail(), f.getDepartment().getCode() };
    }

    @Override
    protected String getHeader() {
        return "id,name,email,departmentCode";
    }

    @Override
    protected String getId(Faculty f) {
        return f.getId();
    }
}
