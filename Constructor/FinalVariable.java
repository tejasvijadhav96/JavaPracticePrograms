public class FinalVariable{
	
	public static void main(String[] args) {
		
		System.out.println("Main method started!!");
		
		final int x = 10; 
		//primitive + final = value fix
		
		System.out.println("X = "+x);
		
		final Student std = new Student(10, "Ram"); 
		// non-primitive + final = value can be modified but reference becomes fix
		
		System.out.println(std.rollNumber);
		System.out.println(std.name);
		
		std.rollNumber = 15;
		std.name = "Sham";
		
		System.out.println(std.rollNumber);
		System.out.println(std.name);
		
		
		Student std2 = new Student(50, "Sachin");
		
		//std = std2;
		
		System.out.println("****************************");
		
		System.out.println(std.rollNumber);
		System.out.println(std.name);
		
		System.out.println("Main method ended!!");
		
	}

}
