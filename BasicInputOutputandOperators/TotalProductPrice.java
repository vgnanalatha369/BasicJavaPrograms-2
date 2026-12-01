package BasicInputOutputandOperators;

import java.util.Scanner;

public class TotalProductPrice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter unit price:");
        double price = sc.nextDouble();

        System.out.println("Enter quantity:");
        int quantity = sc.nextInt();

        double totalPrice = price * quantity;

        System.out.println("Total Price = " + totalPrice);

        sc.close();
    }
}