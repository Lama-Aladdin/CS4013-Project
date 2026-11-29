package model;
import rules.ProgressionRule;
import rules.TaughtPostgradProgressionRule;

public class TaughtPostgradProgramme extends Programme{

  public TaughtPostgradProgramme(String code, String name, int durationYears, Department department){
  super(code, name, durationYears, department);
  }

@Override
  public String getLevel(){
    return "Taught Postgraduate";
  }
  
@Override
  public ProgressionRule getProgressionRule(){
    return new TaughtPostgradProgressionRule();
  }
}
