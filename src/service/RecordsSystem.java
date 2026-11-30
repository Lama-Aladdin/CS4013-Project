package service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import csv.*;
import model.*;
import model.Module;
import rules.ExamBoard;

/**
 * The centre of the records system: holds every repository, loads and saves
 * them, and gives the menus one place to find and add records.
 * Calculations are delegated to other classes rather than done here.
 */
public class RecordsSystem{

  private final DepartmentRepository departments;
  private final FacultyRepository faculty;
  private final ProgrammeRepository programmes;
  private final StudentRepository students;
  private final EnrolmentRepository enrolments;
  private final ModuleRepository modules;
  private final ResultRepository results;

  /**
   * Creates every repository, pointing at the CSV files in the given folder.
   *
   * @param folder the CSV folder, e.g. "csv/"
   */
  public RecordsSystem(String folder) {
    departments = new DepartmentRepository(folder + "departments.csv");
    faculty = new FacultyRepository(folder + "faculty.csv", departments);
    programmes = new ProgrammeRepository(folder + "programmes.csv", departments);
    students = new StudentRepository(folder + "students.csv");
    enrolments = new EnrolmentRepository(folder + "enrolments.csv", students, programmes);
    modules = new ModuleRepository(folder + "modules.csv");
    results = new ResultRepository(folder + "results.csv", modules, students);
    }

  /**
   * Loads every file, in an order where each file can find what it links to:
   * departments, then faculty and programmes, then students, then enrolments,
   * then modules, then results.
   *
   * @throws IOException if a file can't be read
   */
  public void loadAll() throws IOException{
    departments.loadAll();
    faculty.loadAll();
    programmes.loadAll();
    students.loadAll();
    enrolments.loadAll();
    modules.loadAll();
    results.loadAll();
  }

  /**
   * Saves every file.
   *
   * @throws IOException if a file can't be written
   */
  public void saveAll() throws IOException{
    departments.saveAll();
    faculty.saveAll();
    programmes.saveAll();
    students.saveAll();
    enrolments.saveAll();
    modules.saveAll();
    results.saveAll();
  }

  /**
   * @param id the student's ID
   * @return the student, or null if not found
   */
  public Student findStudent(String id){
    return students.findById(id);
  }

  /**
   * @param id the faculty member's ID
   * @return the faculty member, or null if not found
   */
  public Faculty findFaculty(String id){
    return faculty.findById(id);
  }

  /**
   * @param id the department code
   * @return the department, or null if not found
   */
  public Department findDepartment(String id){
    return departments.findById(id);
  }

  /**
   * @param id the programme code
   * @return the programme, or null if not found
   */
  public Programme findProgramme(String id){
    return programmes.findById(id);
  }

  /**
   * Adds a new student.
   *
   * @param s the student to add
   */
  public void addStudent(Student s){
    students.add(s); 
  }

  /**
   * Adds a new programme and links it to its department.
   *
   * @param p the programme to add
   */
  public void addProgramme(Programme p){
    programmes.add(p); 
    p.getDepartment().addProgramme(p);
  
  }

  /**
   * @return all enrolments
   */
  public List<Enrolment> getEnrolments(){
    return enrolments.getAll();
  }

  /**
   * Enrols a student on a programme, starting in year 1.
   *
   * @param studentId the student's ID
   * @param programmeCode the programme's code
   * @param startYear the academic year they start, e.g. "2026/27"
   * @return the new enrolment
   * @throws IllegalArgumentException if the student or programme doesn't exist
   */
  public Enrolment registerStudent(String studentId, String programmeCode, String startYear){
    Student s = findStudent(studentId);
    Programme p = findProgramme(programmeCode);
    if (s == null || p == null) { 
      throw new IllegalArgumentException("Unknown student or programme");
    }
    Enrolment e = new Enrolment(s, p, startYear);
    enrolments.add(e);
    return e;   
  }


  /**
   * @param code the module code
   * @return the module, or null if not found
   */
  public Module findModule(String code){
    return modules.findById(code);
  }

  /**
   * @return all modules
   */
  public List<Module> getModules(){
    return modules.getAll();
  }

  /**
   * Adds a new module.
   *
   * @param m the module to add
   */
  public void addModule(Module m){
    modules.add(m);
  }

  /**
   * Finds the modules taught by a faculty member, matched on the lecturer's name.
   *
   * @param f the faculty member
   * @return the modules they teach
   */
  public List<Module> getModulesTaughtBy(Faculty f){
    List<Module> taught = new ArrayList<>();
    for (Module m : modules.getAll()) {
      if (m.getLecturer().equals(f.getName())) {
        taught.add(m);
      }
    }
    return taught;
  }

  /**
   * Records a student's grade in a module, on their current enrolment.
   *
   * @param studentId the student's ID
   * @param moduleCode the module's code
   * @param gradeText the grade as typed, e.g. "B2"
   * @param attemptType first attempt, annual repeat or link-in
   * @param academicYear the academic year, e.g. "2026/27"
   * @return the new result
   * @throws InvalidGradeException if the grade doesn't exist
   * @throws IllegalArgumentException if the student or module doesn't exist
   */
  public ModuleResult recordResult(String studentId, String moduleCode, String gradeText,
                                   AttemptType attemptType, String academicYear) throws InvalidGradeException {
    Module m = findModule(moduleCode);
    if (m == null || findStudent(studentId) == null) {
      throw new IllegalArgumentException("Unknown student or module");
    }
    Grade g = Grade.fromText(gradeText);
    ModuleResult r = new ModuleResult(m, g, m.getSemester(), attemptType, academicYear);
    results.addFor(studentId, r);
    return r;
  }

  /**
   * Builds the transcript for a student's current enrolment.
   *
   * @param s the student
   * @return the transcript, or null if the student isn't enrolled
   */
  public Transcript getTranscript(Student s){
    Enrolment e = s.getCurrentEnrolment();
    return (e == null) ? null : new Transcript(e);
  }

  /**
   * Holds an exam board for a department: every enrolled student with
   * results is evaluated with their own programme's progression rule.
   *
   * @param d the department holding the board
   * @param academicYear the academic year being reviewed
   * @param semester the semester being reviewed
   * @return one decision per student reviewed
   */
  public List<ProgressionDecision> runExamBoard(Department d, String academicYear, int semester){
    ExamBoard board = new ExamBoard(d, academicYear, semester);
    return board.run(getEnrolments());
  }

}
