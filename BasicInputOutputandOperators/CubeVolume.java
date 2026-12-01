package BasicInputOutputandOperators;

import java.util.Scanner;

public class CubeVolume {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter length of a cube:");
        double length = sc.nextFloat();

        double volume = length*length*length;
        System.out.println("Volume of a cube:"+volume);
    }
}
