import java.util.Scanner;

public class IT26102562Lab10Q1
{
	public static void main(String [] args)
	{
		Scanner input = new Scanner(System.in);
		
		System.out.print("Enter the mark(0 - 100): ");
		int mark = input.nextInt();
		
		assert (mark <=100 && mark >=0) : "Invalid Mark" ;
		
		System.out.println();
		System.out.println("Mark  is validated") ;
		
		char grade = ' ';
		
		if (mark >= 75)
		{
			grade='A' ;
		}
		else if(mark >= 60)
		{
			grade='B' ;
		}
		else if(mark >= 50)
		{
			grade='C' ;
		}
		else if(mark >= 40)
		{
			grade='D' ;
		}
		else
		{
			grade='F' ;
		}
		
		assert (grade =='A' || grade =='B' || grade =='C' || grade =='D' || grade =='F' ) : "Incorrect Grade Assigned" ;
		
		System.out.println("The Grade for the Entered Mark is: "+ grade);
	}
}