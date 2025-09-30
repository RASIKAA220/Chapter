package Chapter;
import java.util.Scanner;

public class program37 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the length of the prism: ");
        double length = scanner.nextDouble();

        System.out.print("Enter the width of the prism: ");
        double width = scanner.nextDouble();

        System.out.print("Enter the height of the prism: ");
        double height = scanner.nextDouble();

        double volume = length * width * height;

        System.out.println("The volume of the rectangular prism is: " + volume);

        scanner.close();
    }
}


