package Chapter;
import java.util.Scanner;

public class program21 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read number of subjects
        System.out.print("Enter the number of subjects: ");
        int n = scanner.nextInt();

        // Array to store grade points
        double[] gradePoints = new double[n];

        // Read grade points for each subject
        System.out.println("Enter the grade points for each subject:");
        for (int i = 0; i < n; i++) {
            System.out.print("Subject " + (i + 1) + ": ");
            gradePoints[i] = scanner.nextDouble();
        }

        // Calculate total grade points
        double total = 0;
        for (double gp : gradePoints) {
            total += gp;
        }

        // Calculate CGPA
        double cgpa = total / n;

        // Display CGPA
        System.out.printf("Your CGPA is: %.2f%n", cgpa);

        scanner.close();
    }
}


