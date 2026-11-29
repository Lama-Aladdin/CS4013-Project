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
import store.BookStore;
import store.LoanStore;
import store.MemberStore;
import model.Book;
import model.Loan;
import model.Member;

public class RecordsSystem{

  private final DepartmentRepository departments;
  private final FacultyRepository faculty;
  private final ProgrammeRepository programmes;
  private final StudentRepository students;
  private final EnrolmentRepository enrolments;
  
  public RecordSystem(String ...){
    departments = new DepartmentRepository( csv + "departments.csv")
    faculty = new FacultyRepository( csv + "faculty.csv")
    programmes = new ProgrammeRepository( csv + "programmes.csv")
    students = new StudentRepository(csv + "students.csv")
    enrolments = new EnrolmentRepository(csv + "enrolments.csv")
    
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
    
  }

  public findFaculty(String ID){
    
  }

  public findDepartment(String ID){
    
  }

  public findProgramme(String ID){
    
  }

  public void addStudent(Student s){
    
  }

  public void addProgramme(Programme p){
    
  }

  
  
}
