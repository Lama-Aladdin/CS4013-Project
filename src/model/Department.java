package model;
import java.util.List;
import java.util.ArrayList;

/**
 * A UL department, which has staff and runs programmes.
 */
public class Department {
  private String name;
  private String code;
  private List<Faculty> staff = new ArrayList<>(); //starts empty, holds Faculty objects
  private List<Programme> programmes = new ArrayList<>(); //starts empty, holds Programme objects

  /**
   * Creates a department with no staff or programmes yet.
   *
   * @param code the department code, e.g. "CSIS"
   * @param name the department's full name
   */
  public Department(String code, String name){
    this.code = code;
    this.name = name;
  }

  /**
   * @return the department code
   */
  public String getCode(){
    return code;
  }

  /**
   * @return the department's full name
   */
  public String getName(){
    return name;
  }

  /**
   * Adds a staff member to this department.
   *
   * @param f the faculty member to add
   */
  public void addStaff(Faculty f){
    staff.add(f);
  }

  /**
   * @return a copy of the staff list
   */
  public List<Faculty> getStaff(){
    return new ArrayList<>(staff);
  }

  /**
   * Finds a staff member by ID.
   *
   * @param id the ID to search for
   * @return the matching faculty member, or null if none matches
   */
  public Faculty findStaff(String id){
    for (Faculty f : staff) {
      if (f.getId().equals(id)) {
        return f;
      }
   }
    return null;
  }

  /**
   * Adds a programme that this department runs.
   *
   * @param p the programme to add
   */
  public void addProgramme(Programme p){
    programmes.add(p);
  }

  /**
   * @return a copy of the list of programmes this department runs
   */
  public List<Programme> getProgrammes(){
    return new ArrayList<>(programmes);
  }
}




