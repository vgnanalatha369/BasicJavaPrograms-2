package BasicInputOutputandOperators;

import java.util.Scanner;

public class convert {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of days:");
        int days =  sc.nextInt();

        int years = days/365;
        int remainingdays  = days%365;
//....'.'[]
        int weeks = remainingdays/7;

        int leftdays = remainingdays%7;

        System.out.println("Total number of days:"+days);
        System.out.println("Number of years:"+years);
        System.out.println("Number of weeks:"+weeks);
        System.out.println("Remaining days left:"+leftdays);

    }
    
}
