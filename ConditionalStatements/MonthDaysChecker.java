package ConditionalStatements;

import java.util.Scanner;

public class MonthDaysChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter month number (1-12):");
        int month = sc.nextInt();

        System.out.println("Enter year:");
        int year = sc.nextInt();

        if (month < 1 || month > 12 || year <= 0) {
            System.out.println("Invalid Input");
        } else if (month == 4 || month == 6 ||
                   month == 9 || month == 11) {
            System.out.println("Month has 30 days");
        } else if (month == 2) {
            if ((year % 400 == 0) ||
                (year % 4 == 0 && year % 100 != 0)) {
                System.out.println("Month has 29 days");
            } else {
                System.out.println("Month has 28 days");
            }
        } else {
            System.out.println("Month has 31 days");
        }

        sc.close();
    }
}