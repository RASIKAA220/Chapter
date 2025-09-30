package Chapter;
import java.util.Scanner;

public class program32 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        System.out.print("Enter the length of side a: ");
        double a = scanner.nextDouble();

        System.out.print("Enter the length of side b: ");
        double b = scanner.nextDouble();
        
        double perimeter = 2 * (a + b);

        System.out.println("The perimeter of the parallelogram is: " + perimeter);

        scanner.close();
    }
}

