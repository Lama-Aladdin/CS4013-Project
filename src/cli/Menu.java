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
    
}
