
public class AutomationTester extends Tester{//subclass
	
    public AutomationTester(String name, int id, double salary, String role, String tool) {
        super(name, id, salary, role);  // Pass the base employee info
    }
	
	@Override
	public void performDuties() {
	    System.out.println(name + " is writing scripts to automate test cases.");
	}
	
	public void writeAutomationScript() {
	    System.out.println(name + " is writing an automation script for regression testing.");
	}

}
