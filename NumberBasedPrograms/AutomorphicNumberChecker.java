package NumberBasedPrograms;

import java.util.Scanner;

public class AutomorphicNumberChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int num = sc.nextInt();

        if (num < 0) {
            System.out.println("Not an Automorphic Number");
        } else {
            int square = num * num;
            int temp = num;
            int divisor = 1;

            while (temp > 0) {
                divisor = divisor * 10;
                temp = temp / 10;
            }

            if (square % divisor == num) {
                System.out.println("Automorphic Number");
            } else {
                System.out.println("Not an Automorphic Number");
            }
        }

        sc.close();
    }
}
