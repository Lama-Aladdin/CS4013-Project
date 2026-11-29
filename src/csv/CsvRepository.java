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
  
  protected CsvRepository(String path){
    this.path = path;    
  } 

  //method loadAll()
  public void loadAll() throws IOException{ //don't know return type to be used
    items.clear();
    Path file = Path.of(path);
    if (!Files.exists(file)){
      return;
    }

    List<String> lines = Files.readAllLines(file);
    for (int i = 1; i < lines.size(); i++){
      String line = lines.get(i);
      if (line.isBlank()){
        continue;
      }
      items.add(fromRow(line.split(",", -1)));
    }
    
    
  }

  public void saveAll() throws IOException{
    List<String> lines = new ArrayList<>();
    lines.add(getHeader());
    for (T item : items) {
      lines.add(String.join(",",toRow(item)));
    }
    Files.write(Path.of(path), lines); 
  }

  public void add(T item){
    items.add(item);
  }

  public List<T> getAll(){
        return new ArrayList<>(items);
  }

  public T findById(String id){
        for (T item : items){
            if (getId(item).equals(id)){
                return item;
            }
        }
        return null;
    }

  protected abstract T fromRow(String[] row);
  protected abstract String[] toRow(T item);
  protected abstract String getHeader();
  protected abstract String getId(T item);
  
}
  
