package model;
import rules.ProgressionRule;
import rules.ResearchProgressionRule;

/**
 * A research programme, e.g. a PhD.
 */
public class ResearchProgramme extends Programme{

  /**
   * Creates a research programme.
   *
   * @param code the programme code
   * @param name the programme's full name
   * @param durationYears how many years the programme lasts
   * @param department the department that runs it
   */
  public ResearchProgramme(String code, String name, int durationYears, Department department){
  super(code, name, durationYears, department);
  }

  /**
   * @return "Research"
   */
@Override
  public String getLevel(){
    return "Research";
  }
  
  /**
   * @return the research progression rule
   */
@Override
  public ProgressionRule getProgressionRule(){
    return new ResearchProgressionRule();
  }
}
