package NumberBasedPrograms;

public class ArmstrongNumbersRange {
    public static void main(String[] args) {

        System.out.println("Armstrong Numbers between 1 and 1000:");

        for (int num = 1; num <= 1000; num++) {

            int temp = num;
            int count = 0;
            int sum = 0;

            int n = num;

            while (n > 0) {
                count++;
                n = n / 10;
            }

            temp = num;

            while (temp > 0) {
                int digit = temp % 10;

                int power = 1;

                for (int i = 1; i <= count; i++) {
                    power = power * digit;
                }

                sum = sum + power;
                temp = temp / 10;
            }

            if (sum == num) {
                System.out.println(num);
            }
        }
    }
}