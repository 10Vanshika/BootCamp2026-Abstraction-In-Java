package AbstractClass;

public abstract class C_02_ITDepartment implements C_01_Employee {

	  public abstract void dept();
      public abstract void salary();
      
      @Override
      public void SetUp() {
    	  System.out.println("Setup: Dell Desktop setup and Additional Mon");
      }
      @Override
      public void support() {
	  System.out.println("Support: ReliSource IT AND HelpDesk");
      }
}
