package NumberBasedPrograms;

import java.util.Scanner;

public class NeonNumberChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int num = sc.nextInt();

        if (num < 0) {
            System.out.println("Not a Neon Number");
        } else {
            int square = num * num;
            int sum = 0;

            while (square > 0) {
                int digit = square % 10;
                sum = sum + digit;
                square = square / 10;
            }

            if (sum == num) {
                System.out.println("Neon Number");
            } else {
                System.out.println("Not a Neon Number");
            }
        }

        sc.close();
    }
}
