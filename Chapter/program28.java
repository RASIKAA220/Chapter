package Chapter;
import java.util.Scanner;

public class program28 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        System.out.print("Enter the length of the first diagonal (d1): ");
        double d1 = scanner.nextDouble();

        System.out.print("Enter the length of the second diagonal (d2): ");
        double d2 = scanner.nextDouble();

       
        double area = 0.5 * d1 * d2;

        
        System.out.println("The area of the rhombus is: " + area);

        scanner.close();
    }
}

