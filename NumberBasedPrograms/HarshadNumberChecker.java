package NumberBasedPrograms;

import java.util.Scanner;

public class HarshadNumberChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int num = sc.nextInt();

        int temp = num;
        int sum = 0;

        if (num <= 0) {
            System.out.println("Invalid Number");
        } else {
            while (temp > 0) {
                int digit = temp % 10;
                sum = sum + digit;
                temp = temp / 10;
            }

            if (num % sum == 0) {
                System.out.println("Harshad Number");
            } else {
                System.out.println("Not a Harshad Number");
            }
        }

        sc.close();
    }
}