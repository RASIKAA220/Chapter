package Chapter;
import java.util.Scanner;

public class program30 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        System.out.print("Enter "
        		+ "radius of the circle: ");
        double radius = scanner.nextDouble();

        
        double perimeter = 2 * Math.PI * radius;

        
        System.out.println("The perimeter (circumference) of the circle is: " + perimeter);

        scanner.close();
    }
}

