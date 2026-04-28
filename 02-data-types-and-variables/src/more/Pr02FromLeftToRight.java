package more;

import java.util.Scanner;

public class Pr02FromLeftToRight {
    public static void main(String[] args) {
        final Scanner SCANNER = new Scanner(System.in);
        int lines = Integer.parseInt(SCANNER.nextLine());

        /*
        * left > right => sum of all digits of left number
        * right > left => sum of all digits of right number
        * */

        for (int l = 0; l < lines; l++) {
            String input = SCANNER.nextLine();
            String leftPart = "";
            String rightPart = "";
            boolean isNextRight = false;

            for (int i = 0; i < input.length(); i++) {
                char c = input.charAt(i);

                if (' ' == c) {
                    isNextRight = true;
                    continue;
                }

                if (!isNextRight) {
                    leftPart += c;
                } else {
                    rightPart += c;
                }
            }

            long left = Long.parseLong(leftPart);
            long right = Long.parseLong(rightPart);
            long max = left > right ? left : right;

            if (max <= 0) {
                // if sum of just digits is considered positive number (if negative -> algo gives always negative sum)
                max *= -1;
            }

            long sumOfDigits = 0;

            while (max != 0) {
                sumOfDigits += max % 10;
                max /= 10;
            }

            System.out.println(sumOfDigits);
        }
    }
}