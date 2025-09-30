package Chapter;
import java.util.Scanner;

public class program27{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input base and height
        System.out.print("Enter the base of the parallelogram: ");
        double base = scanner.nextDouble();

        System.out.print("Enter the height of the parallelogram: ");
        double height = scanner.nextDouble();

        // Calculate area
        double area = base * height;

        // Display result
        System.out.println("The area of the parallelogram is: " + area);

        scanner.close();
    }
}


