package Chapter;
import java.util.Scanner;

public class program25 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read length and width from user
        System.out.print("Enter the length of the rectangle: ");
        double length = scanner.nextDouble();

        System.out.print("Enter the width of the rectangle: ");
        double width = scanner.nextDouble();

        // Calculate area
        double area = length * width;

        // Display the result
        System.out.printf("The area of the rectangle is: %.2f%n", area);

        scanner.close();
    }
}

