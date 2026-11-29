package csv;

import model.Department;

public class DepartmentRepository extends CsvRepository<Department> {
  public DepartmentRepository(String path){
        super(path);
  }

  @Override
    protected Department fromRow(String[] row) {
        return new Department(row[0], row[1]);
    }

  @Override
    protected String[] toRow(Department d) {
        return new String[] { d.getCode(), d.getName() };
    }

  @Override
    protected String getHeader() {
        return "code,name";
    }

  @Override
    protected String getId(Department d) {
        return d.getCode();
    }
}
