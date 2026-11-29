/*
src/csv/CsvRepository.java (package csv;), abstract and generic <T>: ✅
a constructor that takes the file path ✅
loadAll(): start empty if the file doesn't exist, skip the header line and blank lines,
and turn each row into an object 
saveAll(): write the header first, then one row per record
add(T item), getAll() (which returns a copy) and findById(String id)
abstract fromRow(String[] row), toRow(T item), getHeader() and getId(T item)
src/csv/StudentRepository.java: 
extends CsvRepository<Student> (add import model.Student;) 
and uses the columns id,name,email from csv/students.csv.


*/

package csv;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public abstract class CsvRepository<T>{
  private final String path; 
  private final List<T> items = new ArrayList<>();
  
  protected Repository(String path){
    this.path = path;    
  } 

  //method loadAll()
  public void loadAll(){ //don't know return type to be used
    for 
    
    
  }

  public void saveAll(){
    
  }

  
}
  
