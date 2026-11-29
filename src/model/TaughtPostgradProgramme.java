package model;
import rules.ProgressionRule;
import rules.TaughtPostgradProgressionRule;

/**
 * A taught postgraduate programme, e.g. a one-year master's degree,
 * which includes a dissertation module.
 */
public class TaughtPostgradProgramme extends Programme{

  private String dissertation;

  /**
   * Creates a taught postgraduate programme.
   *
   * @param code the programme code
   * @param name the programme's full name
   * @param durationYears how many years the programme lasts
   * @param department the department that runs it
   * @param dissertation the module code of the dissertation, e.g. "CS6999"
   */
  public TaughtPostgradProgramme(String code, String name, int durationYears, Department department, String dissertation){
  super(code, name, durationYears, department);
  this.dissertation = dissertation;
  }

  /**
   * @return "Taught Postgraduate"
   */
@Override
  public String getLevel(){
    return "Taught Postgraduate";
  }
  
  /**
   * @return the taught postgraduate progression rule
   */
@Override
  public ProgressionRule getProgressionRule(){
    return new TaughtPostgradProgressionRule();
  }

  /**
   * @return the module code of this programme's dissertation
   */
  public String getDissertation(){
    return dissertation;
  }
}
