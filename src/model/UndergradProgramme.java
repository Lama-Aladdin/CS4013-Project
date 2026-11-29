/*
Tasks:
extends Programme, calls super(...),
overrides getLevel() to return "Undergraduate", 
"Taught Postgraduate" or "Research".


*/

package model;
import rules.ProgressionRule;
import rules.UndergradProgressionRule;

public class UndergradProgramme extends Programme{

  public UndergradProgramme(String code, String name, int durationYears, Department department){
  super(code, name, durationYears, department);
  }

@Override
  public String getLevel(){
    return "Undergraduate";
  }

@Override
  public ProgressionRule getProgressionRule(){
    return new UndergradProgressionRule();
  }
}
