package Chapter;
import java.util.Scanner;

public class program26 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input base and height
        System.out.print("Enter the base of the isosceles triangle: ");
        double base = scanner.nextDouble();

        System.out.print("Enter the height of the isosceles triangle: ");
        double height = scanner.nextDouble();

        // Calculate area
        double area = 0.5 * base * height;

        // Display result
        System.out.println("The area of the isosceles triangle is: " + area);
        
        scanner.close();
    }
}

