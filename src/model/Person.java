package model;

/**
 * A person in the UL records system.
 * Abstract: only a Student or a Faculty member can be created.
 */
public abstract class Person {
  private String name;
  private String email;
  private String id; // ID is a label, not something to do maths with

  /**
   * Creates a person.
   *
   * @param id the person's ID
   * @param name the person's full name
   * @param email the person's email address
   */
  public Person(String id, String name, String email) {
    this.name = name;
    this.email = email;
    this.id = id;
    }

  /**
   * @return the person's full name
   */
  public String getName() {
    return name;
  }

  /**
   * @return the person's email address
   */
  public String getEmail(){
    return email;
  }

  /**
   * @return the person's ID
   */
  public String getId(){
    return id;
  }

  /**
   * Says what role this person has in the system.
   * Each subclass gives its own answer.
   *
   * @return the role, e.g. "Student" or "Faculty"
   */
  public abstract String getRole();
}
  

  
