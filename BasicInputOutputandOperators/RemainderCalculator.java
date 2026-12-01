package BasicInputOutputandOperators;

import java.util.Scanner;

public class RemainderCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first number:");
        int num1 = sc.nextInt();

        System.out.println("Enter second number:");
        int num2 = sc.nextInt();

        int remainder = num1 % num2;

        System.out.println("Remainder = " + remainder);

        sc.close();
    }
}