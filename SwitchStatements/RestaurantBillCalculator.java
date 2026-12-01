package SwitchStatements;

import java.util.Scanner;

public class RestaurantBillCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("----- Restaurant Menu -----");
        System.out.println("1. Idly - Rs.30");
        System.out.println("2. Dosa - Rs.50");
        System.out.println("3. Poori - Rs.40");
        System.out.println("4. Meals - Rs.100");

        System.out.println("Enter your choice:");
        int choice = sc.nextInt();

        System.out.println("Enter quantity:");
        int quantity = sc.nextInt();

        double price;

        switch (choice) {
            case 1:
                price = 30;
                break;

            case 2:
                price = 50;
                break;

            case 3:
                price = 40;
                break;

            case 4:
                price = 100;
                break;

            default:
                System.out.println("Invalid Food Choice");
                sc.close();
                return;
        }

        if (quantity <= 0) {
            System.out.println("Invalid Quantity");
        } else {
            double totalBill = price * quantity;
            System.out.println("Total Bill = Rs. " + totalBill);
        }

        sc.close();
    }
}