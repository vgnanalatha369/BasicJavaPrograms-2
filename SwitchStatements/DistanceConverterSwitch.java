package SwitchStatements;

import java.util.Scanner;

public class DistanceConverterSwitch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter distance in kilometers:");
        double km = sc.nextDouble();

        System.out.println("1. Kilometers to Meters");
        System.out.println("2. Kilometers to Centimeters");
        System.out.println("3. Kilometers to Miles");

        System.out.println("Enter your choice:");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Meters = " + (km * 1000));
                break;

            case 2:
                System.out.println("Centimeters = " + (km * 100000));
                break;

            case 3:
                System.out.println("Miles = " + (km * 0.621371));
                break;

            default:
                System.out.println("Invalid Choice");
        }

        sc.close();
    }
}
