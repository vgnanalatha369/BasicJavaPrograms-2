package LoopingStatements;

import java.util.Scanner;

public class PowerCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter base:");
        int base = sc.nextInt();

        System.out.println("Enter exponent:");
        int exponent = sc.nextInt();

        long result = 1;

        if (exponent < 0) {
            System.out.println("Negative exponent is not supported");
        } else {
            for (int i = 1; i <= exponent; i++) {
                result = result * base;
            }

            System.out.println("Power = " + result);
        }

        sc.close();
    }
}