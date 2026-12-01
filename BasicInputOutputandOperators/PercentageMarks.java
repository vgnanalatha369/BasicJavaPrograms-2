package BasicInputOutputandOperators;

import java.util.Scanner;

public class PercentageMarks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Telugu marks:");
        int tel = sc.nextInt();

        System.out.println("Enter Hindi marks:");
        int hin = sc.nextInt();

        System.out.println("Enter English marks:");
        int eng = sc.nextInt();

        System.out.println("Enter Maths marks:");
        int mat = sc.nextInt();

        System.out.println("Enter Social marks:");
        int soc = sc.nextInt();

        int sum = tel + hin + eng + mat + soc;

        double percentage = (sum/500.0)*100;

        System.out.println("Total marks:"+sum);
        System.out.println("Total percentage of Five subject marks:"+percentage +"%");





    }
    
}
