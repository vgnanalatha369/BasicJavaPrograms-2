package BasicInputOutputandOperators;


import java.util.Scanner;

public class BillDiscountCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Bill ammount:");
        double Bill = sc.nextDouble();

        System.out.println("Enter discount percentage:");
        double discount = sc.nextDouble();

        double DiscountAmount = (Bill * discount) / 100;

        double TotalBill = Bill - DiscountAmount;

        System.out.println("The origin Bill amount:"+Bill);
        System.out.println("discount added:" +discount);
        System.out.println("Final TotalBill:" +TotalBill);
    }
}

