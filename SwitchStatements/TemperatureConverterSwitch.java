package SwitchStatements;

import java.util.Scanner;

public class TemperatureConverterSwitch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Celsius to Fahrenheit");
        System.out.println("2. Fahrenheit to Celsius");

        System.out.println("Enter your choice:");
        int choice = sc.nextInt();

        double temperature;
        double result;

        switch (choice) {
            case 1:
                System.out.println("Enter temperature in Celsius:");
                temperature = sc.nextDouble();

                result = (temperature * 9 / 5) + 32;

                System.out.println("Fahrenheit = " + result);
                break;

            case 2:
                System.out.println("Enter temperature in Fahrenheit:");
                temperature = sc.nextDouble();

                result = (temperature - 32) * 5 / 9;

                System.out.println("Celsius = " + result);
                break;

            default:
                System.out.println("Invalid Choice");
        }

        sc.close();
    }
}