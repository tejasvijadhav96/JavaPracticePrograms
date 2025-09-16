public class Student {
	
	int rollNumber;
	String name;
	int marks;
	static String schoolName = "Pro-Wings SeedInfotech";
	
	public static void main(String[] args) {
		
		System.out.println("Main method started...");
		
		Student s1 = new Student(); //default constructor
		
		s1.rollNumber = 10;
		s1.name = "Ram";
		s1.marks = 70;
		
		System.out.println("Roll Number: " + s1.rollNumber);
		System.out.println("Name: " + s1.name);
		System.out.println("Marks: " + s1.marks);
		System.out.println("School Name: " + s1.schoolName);
		
		
		Student s2 = new Student(); //default constructor
		
		s2.rollNumber = 20;
		s2.name = "John";
		s2.marks = 80;
		
		System.out.println("Roll Number: " + s2.rollNumber);
		System.out.println("Name: " + s2.name);
		System.out.println("Marks: " + s2.marks);
		System.out.println("School Name: " + s2.schoolName);
		
		System.out.println("Main method ended");
		
		}
}