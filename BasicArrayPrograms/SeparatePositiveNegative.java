package BasicArrayPrograms;

import java.util.Scanner;

public class SeparatePositiveNegative {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        int[] positive = new int[n];
        int[] negative = new int[n];

        int p = 0;
        int ne = 0;

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            if (arr[i] > 0) {
                positive[p] = arr[i];
                p++;
            } else if (arr[i] < 0) {
                negative[ne] = arr[i];
                ne++;
            }
        }

        System.out.println("Positive elements:");
        for (int i = 0; i < p; i++) {
            System.out.print(positive[i] + " ");
        }

        System.out.println("\nNegative elements:");
        for (int i = 0; i < ne; i++) {
            System.out.print(negative[i] + " ");
        }
    }
}
