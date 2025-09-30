package Chapter;
import java.util.Scanner;

public class program44 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input: Units consumed
        System.out.print("Enter the number of units consumed: ");
        int units = scanner.nextInt();

        double bill = calculateBill(units);

        // Output: Total bill
        System.out.println("Electricity Bill = ₹" + bill);
    }

    // Method to calculate bill based on slab rates
    public static double calculateBill(int units) {
        double bill = 0;

        if (units <= 100) {
            bill = units * 1.5;
        } else if (units <= 200) {
            bill = 100 * 1.5 + (units - 100) * 2.5;
        } else if (units <= 300) {
            bill = 100 * 1.5 + 100 * 2.5 + (units - 200) * 4.0;
        } else {
            bill = 100 * 1.5 + 100 * 2.5 + 100 * 4.0 + (units - 300) * 5.0;
        }

        // Add fixed meter charge
        bill += 50;

        return bill;
    }
}

