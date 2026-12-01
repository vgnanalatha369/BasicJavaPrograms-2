package SwitchStatements;

import java.util.Scanner;

public class AreaCalculatorSwitch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Circle");
        System.out.println("2. Rectangle");
        System.out.println("3. Triangle");

        System.out.println("Enter your choice:");
        int choice = sc.nextInt();

        double area;

        switch (choice) {
            case 1:
                System.out.println("Enter radius:");
                double radius = sc.nextDouble();

                area = 3.14 * radius * radius;
                System.out.println("Area of Circle = " + area);
                break;

            case 2:
                System.out.println("Enter length:");
                double length = sc.nextDouble();

                System.out.println("Enter breadth:");
                double breadth = sc.nextDouble();

                area = length * breadth;
                System.out.println("Area of Rectangle = " + area);
                break;

            case 3:
                System.out.println("Enter base:");
                double base = sc.nextDouble();

                System.out.println("Enter height:");
                double height = sc.nextDouble();

                area = 0.5 * base * height;
                System.out.println("Area of Triangle = " + area);
                break;

            default:
                System.out.println("Invalid Choice");
        }

        sc.close();
    }
}
