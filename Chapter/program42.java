package Chapter;
import java.util.Scanner;

public class program42{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input radius and height
        System.out.print("Enter the radius of the cylinder: ");
        double radius = scanner.nextDouble();

        System.out.print("Enter the height of the cylinder: ");
        double height = scanner.nextDouble();

        // Calculate total surface area
        double tsa = 2 * Math.PI * radius * (height + radius);

        // Display result
        System.out.println("The total surface area of the cylinder is: " + tsa);

        scanner.close();
    }
}
