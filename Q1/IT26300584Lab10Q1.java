// Q1

import java.util.Scanner;

public class IT26300584Lab10Q1
{
	public static void main(String[]args)
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("\nEnter the mark(0 - 100): ");
		int mark = sc.nextInt();
		
		// First Assertion - To check if the Mark is in the Vaild Range
		assert (mark >= 0 && mark <= 100) : "Invaild Mark";
		
		// Determine the grade based on the mark 
		char grade;
		
		if (mark >= 75)
		{
			grade = 'A';
		}
		else if (mark >= 60)
		{
			grade = 'B';
		}
		else if (mark >= 50)
		{
			grade = 'C';
		}
		else if (mark >= 40)
		{
			grade = 'D';
		}
		else
		{
			grade = 'F';
		}
		
		// Second Assertion - To check if the Correct Grade is Assigned
		assert  (mark >= 75 && grade == 'A') ||
				(mark >= 60 && mark < 75 && grade == 'B') ||
				(mark >= 50 && mark < 75 && grade == 'C') ||
				(mark >= 40 && mark < 75 && grade == 'D') ||
				(mark >= 40 && grade == 'F') : "Incorrect Grade Assigned";
				
		System.out.println("\nMark is Validated");
		System.out.println("The Grade for the Entered Mark is " + grade);
	}
}
				
				
		