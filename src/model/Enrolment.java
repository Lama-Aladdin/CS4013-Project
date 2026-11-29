package model;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Links one student to one programme, tracks their year of study,
 * and holds their module results.
 */
public class Enrolment{
  private Student student;
  private Programme programme;
  private String startYear;
  private int yearOfStudy;
  private List<ModuleResult> results = new ArrayList<>();

  /**
   * Enrols a student on a programme, starting in year 1,
   * and records the enrolment on the student.
   *
   * @param student the student being enrolled
   * @param programme the programme they are joining
   * @param startYear the academic year they start, e.g. "2026/27"
   */
  public Enrolment(Student student, Programme programme, String startYear){
    this.student = student;
    this.programme = programme;
    this.startYear = startYear;
    this.yearOfStudy = 1;
    student.addEnrolment(this);
  }

  /**
   * @return the enrolled student
   */
  public Student getStudent(){
    return student;
  }

  /**
   * @return the programme the student is enrolled on
   */
  public Programme getProgramme(){
    return programme;
  }

  /**
   * @return the academic year the student started, e.g. "2025/26"
   */
  public String getStartYear(){
    return startYear;
  }

  /**
   * @return the student's current year of study
   */
  public int getYearOfStudy(){
    return yearOfStudy;
  }

  /**
   * Moves the student up one year of study.
   *
   * @throws IllegalStateException if the student is already in the final year
   */
  public void advanceYear(){
    if (yearOfStudy >= programme.getDurationYears()) {
      throw new IllegalStateException("Already in final year");
    } else {
      yearOfStudy++;
    }
  }

  /**
   * Records a module result for this enrolment.
   *
   * @param r the result to add
   */
  public void addResult(ModuleResult r){
    results.add(r);
  }

  /**
   * @return a copy of every result, including repeat attempts
   */
  public List<ModuleResult> getResults(){
    return new ArrayList<>(results);
  }

  /**
   * Gives one result per module: the attempt with the best effective grade.
   * Repeat grades are capped at C3 and the higher grade stands
   * (Handbook 2026/27, section 3.2.6.1).
   *
   * @return the best result for each module
   */
  public List<ModuleResult> getBestResults() {
    Map<String, ModuleResult> best = new LinkedHashMap<>(); 
    for (ModuleResult r : results) {
        String code = r.getModule().getCode();
        ModuleResult current = best.get(code);      
        if (current == null
                || r.getEffectiveGrade().getQpv() > current.getEffectiveGrade().getQpv()) {
            best.put(code, r);                          
        }
    }
    return new ArrayList<>(best.values());
  }

    /**
     * Re-creates an enrolment loaded from a file, at a given year of study.
     *
     * @param student the student
     * @param programme the programme
     * @param startYear the academic year they started
     * @param yearOfStudy their current year of study
     */
    public Enrolment(Student student, Programme programme, String startYear, int yearOfStudy) {
    this(student, programme, startYear);
    this.yearOfStudy = yearOfStudy;
    }

    /**
     * Works out the student's current academic year from their start year
     * and year of study. For example, started "2025/26" and now in year 2
     * gives "2026/27".
     *
     * @return the current academic year, e.g. "2026/27"
     */
    public String getAcademicYear() {
    int first = Integer.parseInt(startYear.substring(0, 4)) + (yearOfStudy - 1);
    int second = (first + 1) % 100;
    return first + "/" + String.format("%02d", second);
}

}
