import java.util.Scanner;

public class IT26102690Lab10Q1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the mark (0 - 100): ");
        int mark = scanner.nextInt();

        // 1. Assert that the mark is within the valid range (0 to 100 inclusive)
        assert (mark >= 0 && mark <= 100) : "Invalid Mark";
        System.out.println("Mark is Validated");

        // 2. Determine the corresponding letter grade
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

        // 3. Assert that the assigned grade is accurate for the given mark
        assert isValidGrade(mark, grade) : "Incorrect Grade Assigned";

        System.out.println("Grade: " + grade);

        scanner.close();
    }

    // Helper method to verify the grade assignment logic
    private static boolean isValidGrade(int mark, char grade) {
        return (mark >= 75 && grade == 'A') ||
               (mark >= 60 && mark <= 74 && grade == 'B') ||
               (mark >= 50 && mark <= 59 && grade == 'C') ||
               (mark >= 40 && mark <= 49 && grade == 'D') ||
               (mark < 40 && grade == 'F');
    }
}