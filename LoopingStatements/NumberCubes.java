package LoopingStatements;

import java.util.Scanner;

public class NumberCubes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter N:");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.println("Cube of " + i + " = " + (i * i * i));
        }

        sc.close();
    }
}