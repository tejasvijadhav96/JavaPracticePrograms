import java.util.Scanner;
public class IfElseIfLadder{
	
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter marks(range 0-100): ");
		int marks=sc.nextInt();
		if(marks < 35)
		{
			System.out.println("Fail");
		}
		else if((marks >= 35) && (marks < 45))
		{
			System.out.println("C Grade!!");
		}
		else if((marks >= 45) && (marks < 55))
		{
			System.out.println("B Grade!!");
		}
		else if((marks >= 55) && (marks < 75))
		{
			System.out.println("A Grade!!");
		}
		else if((marks >= 75) && (marks <= 100))
		{
			System.out.println("First class with Distinction!!");
		}
		else
		{
			System.out.println("INVALID MARKS!!! - marks must be within range of 0-100");
		}
		
	}

}
