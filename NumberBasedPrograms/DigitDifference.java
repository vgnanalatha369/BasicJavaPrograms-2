package NumberBasedPrograms;

import java.util.Scanner;

public class DigitDifference {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int num = sc.nextInt();

        num = Math.abs(num);

        int largest = 0;
        int smallest = 9;

        while (num > 0) {
            int digit = num % 10;

            if (digit > largest) {
                largest = digit;
            }

            if (digit < smallest) {
                smallest = digit;
            }

            num = num / 10;
        }

        int difference = largest - smallest;

        System.out.println("Largest Digit = " + largest);
        System.out.println("Smallest Digit = " + smallest);
        System.out.println("Difference = " + difference);

        sc.close();
    }
}