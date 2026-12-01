package NumberBasedPrograms;

import java.util.Scanner;

public class AmicableNumberChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first number:");
        int num1 = sc.nextInt();

        System.out.println("Enter second number:");
        int num2 = sc.nextInt();

        int sum1 = 0;
        int sum2 = 0;

        if (num1 <= 0 || num2 <= 0 || num1 == num2) {
            System.out.println("Invalid Input");
        } else {

            for (int i = 1; i < num1; i++) {
                if (num1 % i == 0) {
                    sum1 = sum1 + i;
                }
            }

            for (int i = 1; i < num2; i++) {
                if (num2 % i == 0) {
                    sum2 = sum2 + i;
                }
            }

            if (sum1 == num2 && sum2 == num1) {
                System.out.println("Amicable Numbers");
            } else {
                System.out.println("Not Amicable Numbers");
            }
        }

        sc.close();
    }
}
