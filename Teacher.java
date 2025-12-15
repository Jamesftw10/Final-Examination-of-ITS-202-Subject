package Finals;

public class Teacher extends Person {

	String specialization;
	
	Teacher(String name, String idNumber, String department, String specialization) {
		super(name, idNumber, department);
		this.specialization = specialization;
	}
	
	@Override
    public String getAccessLevel() {
        return "Access Level: Teacher – Access to classrooms, faculty rooms, and laboratories.";
    }
	
	@Override
	void displayInfo() {
		super.displayInfo();
		System.out.println("Specialization: " + specialization);
		System.out.println(getAccessLevel());
	}
}
