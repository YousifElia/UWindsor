
public class BackendDeveloper extends Developer{//subclass
	
	public BackendDeveloper(String name, int id, double salary, String role, String language) {
		super(name, id, salary, role);
	}
	
	@Override
	public void performDuties() {
	    System.out.println(name + " is building APIs and ensuring database integration.");
	}

	public void optimizeDatabase() {
	    System.out.println(name + " is optimizing database queries for better performance.");
	}


}
