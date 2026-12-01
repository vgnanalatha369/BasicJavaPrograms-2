package LoopingStatements;

import java.util.Scanner;

public class ReverseMultiples {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int num = sc.nextInt();

        System.out.println("Enter N:");
        int n = sc.nextInt();

        for (int i = n; i >= 1; i--) {
            System.out.println(num + " x " + i + " = " + (num * i));
        }

        sc.close();
    }
}
