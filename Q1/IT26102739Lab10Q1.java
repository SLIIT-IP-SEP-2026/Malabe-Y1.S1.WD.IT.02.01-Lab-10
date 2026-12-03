import java.util.Scanner;

public class IT26102739Lab10Q1 
{
    public static void main(String[] args) 
	{
        
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter the mark (0 - 100): ");
        int mark = input.nextInt();
        
		//Part a --- To validate the entered mark
		//If the mark is not in between 0 and 100, then an Assertion Error is thrown.
        assert (mark >= 0 && mark <= 100) : "Invalid Mark";
		
		System.out.println("Mark is Validated"); //Only if the condition is true
        
		//Part b --- To determine the grade, accroding to the entered mark
        char grade;
        
        if (mark >= 75){
            grade = 'A';
        } else if (mark >= 60){
            grade = 'B';
        } else if (mark >= 50){
            grade = 'C';
        } else if (mark >= 40){
            grade = 'D';
        } else{
            grade = 'F';
        }
        
		//If the assigned grade doen't match the given mark range, then an Assersion Error is thrown.
        assert (mark >= 75 && grade == 'A') ||
               (mark >= 60 && mark < 75 && grade == 'B') ||
               (mark >= 50 && mark < 60 && grade == 'C') ||
               (mark >= 40 && mark < 50 && grade == 'D') ||
               (mark < 40 && grade == 'F') : "Incorrect Grade Assigned";
        
		System.out.println("The Grade for the Entered Mark is : " + grade);
        
    }
}
