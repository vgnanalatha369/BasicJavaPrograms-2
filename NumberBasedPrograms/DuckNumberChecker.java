package NumberBasedPrograms;

import java.util.Scanner;

public class DuckNumberChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        String num = sc.next();

        boolean isDuck = false;

        if (num.charAt(0) != '0' && !num.startsWith("-")) {
            for (int i = 1; i < num.length(); i++) {
                if (num.charAt(i) == '0') {
                    isDuck = true;
                    break;
                }
            }
        }

        if (isDuck) {
            System.out.println("Duck Number");
        } else {
            System.out.println("Not a Duck Number");
        }

        sc.close();
    }
}