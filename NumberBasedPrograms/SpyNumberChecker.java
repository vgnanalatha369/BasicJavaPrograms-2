package NumberBasedPrograms;

import java.util.Scanner;

public class SpyNumberChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int num = sc.nextInt();

        int temp = num;
        int sum = 0;
        int product = 1;

        if (num <= 0) {
            System.out.println("Invalid Number");
        } else {
            while (temp > 0) {
                int digit = temp % 10;

                sum = sum + digit;
                product = product * digit;

                temp = temp / 10;
            }

            if (sum == product) {
                System.out.println("Spy Number");
            } else {
                System.out.println("Not a Spy Number");
            }
        }

        sc.close();
    }
}