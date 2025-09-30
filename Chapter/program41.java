package Chapter;
import java.util.Scanner;

public class program41 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        System.out.print("Enter the radius of the cylinder: ");
        double radius = scanner.nextDouble();

        System.out.print("Enter the height of the cylinder: ");
        double height = scanner.nextDouble();

        
        double csa = 2 * Math.PI * radius * height;

        System.out.println("The curved surface area of the cylinder is: " + csa);

        scanner.close();
    }
}


