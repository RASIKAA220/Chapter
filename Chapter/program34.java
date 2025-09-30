package Chapter;
import java.util.Scanner;

public class program34 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

      
        System.out.print("Enter the length of a side of the square: ");
        double side = scanner.nextDouble();

        
        double perimeter = 4 * side;

        
        System.out.println("The perimeter of the square is: " + perimeter);

        scanner.close();
    }
}

