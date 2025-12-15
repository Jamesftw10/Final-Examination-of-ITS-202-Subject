package Finals;

public class Person {
	
	String name;
	String idNumber;
	String department;
	
	
	public Person(String name, String idNumber, String department) {
        this.name = name;
        this.idNumber = idNumber;
        this.department = department;
    }
	
	 public String getAccessLevel() {
	        return "Access Level: Student – Access to classrooms, library, and computer labs.";
	    }



	
	void displayInfo() {
		System.out.println("Name: " + name);
		System.out.println("ID Number: " + idNumber);
		System.out.println("Department: " + department);


		
	}
	
}
	
   