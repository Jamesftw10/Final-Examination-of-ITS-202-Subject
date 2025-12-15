package Finals;

public class Staff extends Person{

	String role;
	
	Staff(String name, String idNumber, String department, String role) {
		super(name, idNumber, department);
		this.role = role;
	}
	
	@Override
	public String getAccessLevel() {
		return "Access Level: Staff – Access to administrative offices and service areas."; 
	}
	
	@Override
	void displayInfo() {
		super.displayInfo();
		System.out.println("Role: " + role);
		System.out.println(getAccessLevel());
	}
	
	
}
