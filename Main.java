package Finals;

public class Main {

	public static void main(String[] args) {
		
		Student student = new Student (
				"Andrew Santos",
				"2024-00213",
				"CIT",
				"BSIT"
			);
		
		Teacher teacher = new Teacher(
	            "Prof. Liza Mercado", 
	            "2023-00891", 
	            "CBA", 
	            "Accounting"
	        );
		
		Staff staff = new Staff(
	            "Mr. Glenn Dela Cruz", 
	            "2021-00340", 
	            "Admin Office", 
	            "Registrar Clerk"
	        );
		
		System.out.println("===== STUDENT PROFILE =====");
        student.displayInfo();
        System.out.println(); 

        System.out.println("===== TEACHER PROFILE =====");
        teacher.displayInfo();
        System.out.println(); 

        System.out.println("===== STAFF PROFILE =====");
        staff.displayInfo();
    }
}
		
		

