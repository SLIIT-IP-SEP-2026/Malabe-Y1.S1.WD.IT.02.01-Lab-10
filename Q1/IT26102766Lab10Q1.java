import java.util.Scanner;

public class IT26102766Lab10Q1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
		
		System.out.println();

        System.out.print("Enter the mark (0 - 100): ");
        int mark = input.nextInt();

        // Validate the mark 
        assert mark >= 0 && mark <= 100 : "Invalid Mark";
		System.out.println("Mark is Validated");

        // Determine the grade
        char grade;
        if (mark < 40) {
            grade = 'F';
        } else if (mark < 50) {
            grade = 'D';
        } else if (mark < 60) {
            grade = 'C';
        } else if (mark < 75) {
            grade = 'B';
        } else {
            grade = 'A';
        }

        // Verify the grade
        assert (mark >= 75 && grade == 'A')
            || (mark >= 60 && mark < 75 && grade == 'B')
            || (mark >= 50 && mark < 60 && grade == 'C')
            || (mark >= 40 && mark < 50 && grade == 'D')
            || (mark < 40 && grade == 'F') : "Incorrect Grade Assigned";

        System.out.println("The Grade for the Entered Mark is: " + grade);
		
		System.out.println();
    }
}