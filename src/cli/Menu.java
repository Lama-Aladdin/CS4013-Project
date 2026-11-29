package cli;

public abstract class Menu{
  protected final title;
  protected final system;
  protected final scanner;

  public Menu(final title, final system, final scanner){
    this.title = title;
    this.system = system;
    this.scanner = scanner;
  }

  public void run(){
    for(options){}
    
  }

  public void abstract showOptions(){
    
  }

  public void abstract handleChoice(){
    
  }
  
}
