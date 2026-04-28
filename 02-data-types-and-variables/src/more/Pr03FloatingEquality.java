package more;

import java.util.Scanner;

public class Pr03FloatingEquality {
    public static void main(String[] args) {
        final Scanner SCANNER = new Scanner(System.in);
        final double EPS = 0.000001;
//    5.00000001 5.00000003

        double a = Double.parseDouble(SCANNER.nextLine());
        double b = Double.parseDouble(SCANNER.nextLine());

        double max;
        double min;

        if (a > b) {
            max = a;
            min = b;
        } else {
            max = b;
            min = a;
        }

        double delta = max - min;
        System.out.println("esp: " + EPS);
        System.out.println("Delta: " + delta);
        System.out.println(EPS > delta ? "True" : "False");

        /* TODO: Border case scenario
        4.999999
        4.999998
        esp: 1.0E-6
        Delta: 1.000000000139778E-6
        False
        */
    }
}