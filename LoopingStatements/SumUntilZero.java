package LoopingStatements;

import java.util.Scanner;

public class SumUntilZero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num;
        int sum = 0;

        do {
            System.out.println("Enter a number (0 to stop):");
            num = sc.nextInt();

            sum = sum + num;

        } while (num != 0);

        System.out.println("Sum = " + sum);

        sc.close();
    }
}
