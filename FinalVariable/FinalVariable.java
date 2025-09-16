public class FinalVariable{
	
	public static void main(String[] args) {
		
		System.out.println("main method started!!");
		
		final int x = 10; 
		//primitive + final = value fix
		
		System.out.println("X = "+x);
		
		final Student std = new Student(10, "Ram"); 
		// non-primitive + final = value can be modified but reference becomes fix
		
		System.out.println(std.rollNumber);
		System.out.println(std.name);
		
		System.out.println("---------------------------");
		std.rollNumber = 20;
		std.name = "Sachin";
		
		System.out.println(std.rollNumber);
		System.out.println(std.name);
		
		
		Student std2 = new Student(50, "Ram");
		
		//std = std2;//cannot reassign the reference of std(final variable) to point to reference of std2 
		
		System.out.println("--------------------------");
		
		System.out.println(std.rollNumber);
		System.out.println(std.name);
		
		System.out.println("main method ended!!");
		
	}

}
