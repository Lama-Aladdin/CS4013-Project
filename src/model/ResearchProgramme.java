package model;
import rules.ProgressionRule;
import rules.ResearchProgressionRule;

public class ResearchProgramme extends Programme{

  public ResearchProgramme(String code, String name, int durationYears, Department department){
  super(code, name, durationYears, department);
  }

@Override
  public String getLevel(){
    return "Research";
  }
  
@Override
  public ProgressionRule getProgressionRule(){
    return new ResearchProgressionRule();
  }
}
