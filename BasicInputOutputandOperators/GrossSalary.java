package BasicInputOutputandOperators;

 import java.util.Scanner;

public class GrossSalary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Employee Salary:");
        double salary = sc.nextDouble();

        System.out.println("Enter HRA:");
        double HRA = sc.nextDouble();

        System.out.println("Enter DA:");
        double DA = sc.nextDouble();

        double GrossSalary = salary+HRA+DA;

        System.out.println("Employee's Gross Salary:"+GrossSalary);
    }
    
}
