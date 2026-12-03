import java.util.Scanner;

 public class IT26102404Lab10Q1A {

     public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
	
       System.out.print("Enter the mark (0 - 100): ");
       int mark = scanner.nextInt();

       // Assert that the mark is between 0 and 100 (inclusive)
       assert (mark >= 0 && mark <= 100) : "Invalid Mark";
        System.out.println("Mark is Validated")
	 }
		