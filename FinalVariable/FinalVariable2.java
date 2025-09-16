public class FinalVariable2 {
	
	
	public static void main(String[] args) {
		
		System.out.println("main method started!!");
		
		final int x = 10; //primitive + final = value fix
		
		System.out.println("X = "+x);
		
		final Integer y = 20;
		
		System.out.println("Y = "+y);
		
		//y = 40; // cannot assign a value to final variable y
		
		System.out.println("Y after change = "+y);
		
		
	}

}
