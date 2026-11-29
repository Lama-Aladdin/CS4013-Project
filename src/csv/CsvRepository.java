package csv;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Loads and saves one type of record from a CSV file.
 * Each subclass says how to turn a row into an object and back.
 *
 * @param <T> the type of record stored, e.g. Student
 */
public abstract class CsvRepository<T>{
  
  private final String path; 
  private final List<T> items = new ArrayList<>();
  
  /**
   * Creates a repository for one CSV file.
   *
   * @param path the CSV file to read and write, e.g. "csv/students.csv"
   */
  protected CsvRepository(String path){
    this.path = path;    
  } 

  /**
   * Reads every record from the file, skipping the header line and blank lines.
   * Starts empty if the file doesn't exist.
   *
   * @throws IOException if the file can't be read
   */
  public void loadAll() throws IOException{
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

  /**
   * Writes every record to the file, header line first.
   *
   * @throws IOException if the file can't be written
   */
  public void saveAll() throws IOException{
    List<String> lines = new ArrayList<>();
    lines.add(getHeader());
    for (T item : items) {
      lines.add(String.join(",",toRow(item)));
    }
    Files.write(Path.of(path), lines); 
  }

  /**
   * Adds a record. It is written to the file on the next saveAll().
   *
   * @param item the record to add
   */
  public void add(T item){
    items.add(item);
  }

  /**
   * @return a copy of all records
   */
  public List<T> getAll(){
        return new ArrayList<>(items);
  }

  /**
   * Finds a record by its ID.
   *
   * @param id the ID to search for
   * @return the matching record, or null if none matches
   */
  public T findById(String id){
        for (T item : items){
            if (getId(item).equals(id)){
                return item;
            }
        }
        return null;
    }

  /**
   * Turns one CSV row into an object.
   *
   * @param row the values in the row, in column order
   * @return the object built from the row
   */
  protected abstract T fromRow(String[] row);

  /**
   * Turns an object into one CSV row.
   *
   * @param item the object to convert
   * @return the values for the row, in column order
   */
  protected abstract String[] toRow(T item);

  /**
   * @return the header line of the CSV file, e.g. "id,name,email"
   */
  protected abstract String getHeader();

  /**
   * @param item a record
   * @return the record's unique ID
   */
  protected abstract String getId(T item);
  
}
