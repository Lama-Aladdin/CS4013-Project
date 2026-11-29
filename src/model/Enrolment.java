/*
A field can hold another object, not just text/numbers
Thats how classes link together:
an enrolment holds a student and a programme
logic method checks a rule before changing anything
rule broken -> throw new IllegalStateException("reason")

*/

/* Tasks:
fields student (Student), programme (Programme), startYear (String, e.g. "2026/27") and yearOfStudy (int)
a constructor that takes student, programme and startYear. It sets yearOfStudy to 1 and calls student.addEnrolment(this).
a getter for each field
advanceYear(): if the student is already in the final year (programme.getDurationYears()), throw an IllegalStateException. Otherwise, add 1 to yearOfStudy.

update student.java
*/
package model;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;


public class Enrolment{
  private Student student;
  private Programme programme;
  private String startYear;
  private int yearOfStudy;
  private List<ModuleResult> results = new ArrayList<>();

  public Enrolment(Student student, Programme programme, String startYear){
    this.student = student;
    this.programme = programme;
    this.startYear = startYear;
    this.yearOfStudy = 1;
    student.addEnrolment(this);
  }

  public Student getStudent(){
    return student;
  }

  public Programme getProgramme(){
    return programme;
  }

  public String getStartYear(){
    return startYear;
  }

  public int getYearOfStudy(){
    return yearOfStudy;
  }

  public void advanceYear(){
    if (yearOfStudy >= programme.getDurationYears()) {
      throw new IllegalStateException("Already in final year");
    } else {
      yearOfStudy++;
    }
  }

  public void addResult(ModuleResult r){
    results.add(r);
  }

  public List<ModuleResult> getResults(){
    return new ArrayList<>(results);
  }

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
    }
    return new ArrayList<>(best.values());

    public Enrolment(Student student, Programme programme, String startYear, int yearOfStudy) {
    this(student, programme, startYear);
    this.yearOfStudy = yearOfStudy;
    }

    public String getAcademicYear() {
    int first = Integer.parseInt(startYear.substring(0, 4)) + (yearOfStudy - 1);
    int second = (first + 1) % 100;
    return first + "/" + String.format("%02d", second);
}

}
