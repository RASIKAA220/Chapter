package Chapter;
import java.util.Scanner;

public class program29 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        System.out.print("Enter the length of a side of the equilateral triangle: ");
        double side = scanner.nextDouble();

        
        double area = (Math.sqrt(3) / 4) * side * side;

        
        System.out.println("The area of the equilateral triangle is: " + area);

        scanner.close();
    }
}

