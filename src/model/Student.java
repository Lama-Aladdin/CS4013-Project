package model;

import java.util.ArrayList;
import java.util.List;

/**
 * A student registered in the UL records system.
 */
public class Student extends Person {

  private List<Enrolment> enrolments = new ArrayList<>();

  /**
   * Creates a student with no enrolments yet.
   *
   * @param id the student's ID
   * @param name the student's full name
   * @param email the student's email address
   */
  public Student( String id, String name, String email){
    super(id,name,email);
    }

  /**
   * @return "Student"
   */
  @Override
  public String getRole(){
    return "Student";
  }

  /**
   * Records an enrolment for this student.
   * Called automatically by the Enrolment constructor.
   *
   * @param e the enrolment to add
   */
  public void addEnrolment(Enrolment e){
    enrolments.add(e);
  }

  /**
   * @return a copy of all of this student's enrolments
   */
  public List<Enrolment> getEnrolments(){
    return new ArrayList<>(enrolments);
  }

  /**
   * @return the student's most recent enrolment, or null if they have none
   */
  public Enrolment getCurrentEnrolment(){
    if (enrolments.isEmpty()) {
      return null;
    }
    return enrolments.get(enrolments.size() - 1);
  }

}
