package LoopingStatements;

import java.util.Scanner;

public class EvenOddDigitCounter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int num = sc.nextInt();

        num = Math.abs(num);

        int even = 0;
        int odd = 0;

        if (num == 0) {
            even = 1;
        }

        while (num > 0) {
            int digit = num % 10;

            if (digit % 2 == 0) {
                even++;
            } else {
                odd++;
            }

            num = num / 10;
        }

        System.out.println("Even Digits = " + even);
        System.out.println("Odd Digits = " + odd);

        sc.close();
    }
}