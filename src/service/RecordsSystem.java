/*
Tasks:
• a constructor taking the folder ("csv/") that creates your 5 repositories in the right order,
with a comment where Hugh's and Lama's repositories go ✅

• loadAll() and saveAll(), loading in the right order: departments → faculty, 
programmes → students → enrolments✅

• findStudent, findFaculty, findDepartment and 
findProgramme (each takes an ID)

• addStudent(Student s) and addProgramme(Programme p)

• registerStudent(String studentId, String programmeCode,
String startYear), which returns the new Enrolment and throws IllegalArgumentException
if the student or programme doesn't exist

• getEnrolments(), returning all enrolments


*/

package service;

import java.io.IOException;
import java.util.List;
import csv.*;
import model.*;

public class RecordsSystem{

  private final DepartmentRepository departments;
  private final FacultyRepository faculty;
  private final ProgrammeRepository programmes;
  private final StudentRepository students;
  private final EnrolmentRepository enrolments;
  
  public RecordsSystem(String folder) {
    departments = new DepartmentRepository(folder + "departments.csv");
    faculty = new FacultyRepository(folder + "faculty.csv", departments);
    programmes = new ProgrammeRepository(folder + "programmes.csv", departments);
    students = new StudentRepository(folder + "students.csv");
    enrolments = new EnrolmentRepository(folder + "enrolments.csv", students, programmes);
    }

  public void loadAll() throws IOExceeption{
    departments.loadAll();
    faculty.loadAll();
    programmes.loadAll();
    student.loadAll();
    enrolments.loadAll();
  }

  public void saveAll() throws IOException{
    departments.saveAll();
    faculty.saveAll();
    programmes.saveAll();
    student.saveAll();
    enrolments.saveAll();
  }

  //?
  public findStudent(String ID){
    return students.findById(id);
  }

  public findFaculty(String ID){
    return faculty.findById(id);
  }

  public findDepartment(String ID){
    return departments.findById(id);
  }

  public findProgramme(String ID){
    return programme.findById(id);
  }

  //?
  public void addStudent(Student s){
    students.add(s); 
  }

  public void addProgramme(Programme p){
    programmes.add(p); 
    p.getDepartment().addProgramme(p);
  
  }

  public List<Enrolment> getEnrolments(){
    return enrolments.getAll();
  }

  public Enrolment registerStudent(String studentId, String programmeCode, String startYear){
    Student = findStudent(studentId);
    Programme p = findProgramme(programmeCode);
    if (s == null || p == null) { 
      throw new IllegalArgumentException("Unknown student or programme");
    }
    Enrolment e = new Enrolment(s, p, startYear);
    enrolments.add(e);
    return e;   
  }

}
