import java.util.Scanner;

public class SwitchCase{
	
	public static void main(String[] args){
	
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter T-shirt size: ");
		String inputSize=sc.next();
		inputSize=inputSize.toUpperCase();
		System.out.println("Entered Size is: "+inputSize);
		int tshirtSizeInNumber = calculateSizeInNumber(inputSize);
		
		System.out.println("T-shirt size in number is : "+tshirtSizeInNumber);
		
	}


	private static int calculateSizeInNumber(String inputSize){
	
		int result=0;
		switch(inputSize){
			
			case "SMALL":
				result=28;
				System.out.println("Assigning 28 as size.");
				break;
				
			case "MEDIUM":
				result=32;
				System.out.println("Assigning 32 as size.");
				break;
				
			case "LARGE":
				result=40;
				System.out.println("Assigning 40 as size.");
				break;

			case "EXTRA_LARGE":
				result = 42;
				System.out.println("Assigning 42 as size.");
				break;
			
			default:
				System.out.println("Invalid Size!!!");	
		}
		
		return result;
	}
}