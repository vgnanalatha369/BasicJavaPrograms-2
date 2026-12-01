package ConditionalStatements;

import java.util.Scanner;

public class EmployeeBonusCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter employee salary:");
        double salary = sc.nextDouble();

        System.out.println("Enter years of experience:");
        int years = sc.nextInt();

        double bonus;

        if (salary < 0 || years < 0) {
            System.out.println("Invalid Input");
        } else if (years < 2) {
            bonus = 0;
            System.out.println("Bonus = " + bonus);
        } else if (years <= 5) {
            bonus = salary * 5 / 100;
            System.out.println("Bonus = " + bonus);
        } else {
            bonus = salary * 10 / 100;
            System.out.println("Bonus = " + bonus);
        }

        sc.close();
    }
}