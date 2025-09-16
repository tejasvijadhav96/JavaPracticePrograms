public class Student2 {
	
	int rollNumber;
	String name;
	int marks;
	static String schoolName = "Pro-Wings SeedInfotech";


	public Student2(int marks, String name)  //parameterized constructor
	{
		this.marks = marks;
		this.name = name;
	}
	
	public Student2(String name)
	{
		this.name = name;
	}


	public Student2(){}//no-arg constructor
	
	public Student2(int rollNumber, String name, int marks) //parameterized constructor
	{
		this.rollNumber = rollNumber;
		this.name = name;
		this.marks = marks;
	}
	
	public static void main(String[] args) {
		
		System.out.println("Main method started...");
		
		Student2 s1 = new Student2(10, "Ram", 75);
		
		System.out.println("Roll Number: " + s1.rollNumber);
		System.out.println("Name: " + s1.name);
		System.out.println("Marks: " + s1.marks);
		System.out.println("School Name: " + s1.schoolName);
		

		Student2 s2 = new Student2("Shyam");
		
		System.out.println("Roll Number: " + s2.rollNumber);
		System.out.println("Name: " + s2.name);
		System.out.println("Marks: " + s2.marks);
		System.out.println("School Name: " + s2.schoolName);

		Student2 s3 = new Student2(30, "Sita", 98);
		
		System.out.println("Roll Number: " + s3.rollNumber);
		System.out.println("Name: " + s3.name);
		System.out.println("Marks: " + s3.marks);
		System.out.println("School Name: " + s3.schoolName);

		System.out.println("Main method ended...");
		
	}
	

}