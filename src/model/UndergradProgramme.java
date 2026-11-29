package model;
import rules.ProgressionRule;
import rules.UndergradProgressionRule;

/**
 * An undergraduate programme, e.g. a four-year bachelor's degree.
 */
public class UndergradProgramme extends Programme{

  /**
   * Creates an undergraduate programme.
   *
   * @param code the programme code
   * @param name the programme's full name
   * @param durationYears how many years the programme lasts
   * @param department the department that runs it
   */
  public UndergradProgramme(String code, String name, int durationYears, Department department){
  super(code, name, durationYears, department);
  }

  /**
   * @return "Undergraduate"
   */
@Override
  public String getLevel(){
    return "Undergraduate";
  }

  /**
   * @return the undergraduate progression rule
   */
@Override
  public ProgressionRule getProgressionRule(){
    return new UndergradProgressionRule();
  }
}
