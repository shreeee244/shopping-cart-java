import java.util.Scanner;

public class ShoppingCart {
public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Get user input
    System.out.print("What item would you like to buy?: ");
        String item = scanner.nextLine();

    System.out.print("How many would you like to buy?: ");
        int quantity = scanner.nextInt();

    System.out.print("What is the price of each item?: $");
        double price = scanner.nextDouble();

        // Calculate total
        double total = price * quantity;

        // Display receipt
        System.out.println("================");
        System.out.println("  RECEIPT ");
        System.out.println("Item: " + item);
        System.out.println("Quantity: " + quantity);
        System.out.println("Price per item: $" + price);
        System.out.println("Total: $" + total);
        System.out.println("================");

        scanner.close();
    }
}