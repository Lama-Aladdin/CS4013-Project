package model;

/**
 * A member of teaching staff, who belongs to one department.
 */
public class Faculty extends Person {
   private Department department;

  /**
   * Creates a faculty member.
   *
   * @param id the faculty member's ID
   * @param name the faculty member's full name
   * @param email the faculty member's email address
   * @param department the department they work in
   */
  public Faculty(String id, String name, String email, Department department){
    super(id, name, email);
    this.department = department;
  }

  /**
   * @return "Faculty"
   */
@Override
  public String getRole() {
    return "Faculty";
      }

  /**
   * @return the department this faculty member works in
   */
  public Department getDepartment(){
    return department;
  }
}
