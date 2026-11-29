package csv;

import model.Department;

/**
 * Loads and saves departments from csv/departments.csv.
 * Columns: code, name.
 */
public class DepartmentRepository extends CsvRepository<Department> {

  /**
   * @param path the departments CSV file
   */
  public DepartmentRepository(String path){
        super(path);
  }

  /**
   * @param row the values code, name
   * @return the department
   */
  @Override
    protected Department fromRow(String[] row) {
        return new Department(row[0], row[1]);
    }

  /**
   * @param d the department
   * @return the values code, name
   */
  @Override
    protected String[] toRow(Department d) {
        return new String[] { d.getCode(), d.getName() };
    }

  /**
   * @return "code,name"
   */
  @Override
    protected String getHeader() {
        return "code,name";
    }

  /**
   * @param d the department
   * @return the department code
   */
  @Override
    protected String getId(Department d) {
        return d.getCode();
    }
}
