package ConditionalStatements;

import java.util.Scanner;

public class DigitCountChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int num = sc.nextInt();

        int n = Math.abs(num);

        if (n >= 10 && n <= 99) {
            System.out.println("Two-Digit Number");
        } else if (n >= 100 && n <= 999) {
            System.out.println("Three-Digit Number");
        } else if (n >= 1000) {
            System.out.println("More Than Three-Digit Number");
        } else {
            System.out.println("Single-Digit Number");
        }

        sc.close();
    }
}
