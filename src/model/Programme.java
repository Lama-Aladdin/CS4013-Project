package model;
import rules.ProgressionRule;

/**
 * A programme of study run by a department.
 * Abstract: only a specific type (undergraduate, taught postgraduate
 * or research) can be created, and each type supplies its own level
 * and progression rule.
 */
public abstract class Programme {
  private String code;
  private String name;
  private int durationYears;
  private Department department;

  /**
   * Creates a programme.
   *
   * @param code the programme code, e.g. "LM121"
   * @param name the programme's full name
   * @param durationYears how many years the programme lasts
   * @param department the department that runs it
   */
  public Programme(String code, String name, int durationYears, Department department){
    this.code = code;
    this.name = name;
    this.durationYears = durationYears;
    this.department = department;
  }

  /**
   * @return the programme code
   */
  public String getCode(){
    return code;
  }

  /**
   * @return the programme's full name
   */
  public String getName(){
    return name;
  }

  /**
   * @return how many years the programme lasts
   */
  public int getDurationYears(){
    return durationYears;
  }

  /**
   * @return the department that runs this programme
   */
  public Department getDepartment(){
    return department;
  }

  /**
   * Says what level this programme is.
   * Each subclass gives its own answer.
   *
   * @return the level, e.g. "Undergraduate"
   */
  public abstract String getLevel();

  /**
   * Gives the progression rule used for this type of programme.
   * Each subclass returns its own rule, so an exam board can
   * evaluate any student without knowing the programme type.
   *
   * @return this programme's progression rule
   */
  public abstract ProgressionRule getProgressionRule();
  
  
}
