import java.util.Scanner;

public class IT26101820Lab10Q1B {
    
	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the mark (0 - 100): ");
        int mark = scanner.nextInt();

        // Part (a): Assert that the mark is between 0 and 100 (inclusive)
        assert (mark >= 0 && mark <= 100) : "Invalid Mark";
        System.out.println("Mark is Validated");

        
        char grade;
        if (mark >= 75) {
            grade = 'A';
        } else if (mark >= 60) {
            grade = 'B';
        } else if (mark >= 50) {
            grade = 'C';
        } else if (mark >= 40) {
            grade = 'D';
        } else {
            grade = 'F';
        }

        // Assert that the assigned grade matches the range
        boolean isGradeCorrect =
                (mark >= 75 && grade == 'A') ||
                (mark >= 60 && mark <= 74 && grade == 'B') ||
                (mark >= 50 && mark <= 59 && grade == 'C') ||
                (mark >= 40 && mark <= 49 && grade == 'D') ||
                (mark >= 0 && mark < 40 && grade == 'F');

        assert isGradeCorrect : "Incorrect Grade Assigned";

        System.out.println("Grade: " + grade);

      
    }
}