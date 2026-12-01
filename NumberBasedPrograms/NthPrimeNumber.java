package NumberBasedPrograms;

import java.util.Scanner;

public class NthPrimeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter N:");
        int n = sc.nextInt();

        int count = 0;
        int num = 2;

        if (n <= 0) {
            System.out.println("Enter a positive number");
        } else {
            while (count < n) {

                boolean isPrime = true;

                for (int i = 2; i <= num / 2; i++) {
                    if (num % i == 0) {
                        isPrime = false;
                        break;
                    }
                }

                if (isPrime) {
                    count++;
                }

                if (count == n) {
                    System.out.println("Nth Prime Number = " + num);
                    break;
                }

                num++;
            }
        }

        sc.close();
    }
}
