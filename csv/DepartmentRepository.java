package csv;

import model.Department;

public class DepartmentRepository extends CsvRepository<Department> {
  public DepartmentRepository(String path){
        super(path);
  }

  @Override
    protected Department{
      return Department(row[0], row[1]); 
    }

  @Override 
    protected {
      return (
    } //unsure?

  @Override
    protected String getHeader(){
      return "" //?
  }

  @Override
    protected String getId(){
      return //?
      }
}
