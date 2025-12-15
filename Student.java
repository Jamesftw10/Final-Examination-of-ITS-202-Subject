package Finals;

public class Student extends Person{
	
	String course;
	
	Student(String name, String idNumber, String department, String course) {
		super(name, idNumber, department);
		this.course = course;
	}
	
	@Override
    public String getAccessLevel() {
        return "Access Level: Student – Access to classrooms, library, and computer labs.";
    }
	
	@Override
	 void displayInfo() {
		super.displayInfo();
		System.out.println("Course: " + course);
		System.out.println(getAccessLevel());
	}
}
