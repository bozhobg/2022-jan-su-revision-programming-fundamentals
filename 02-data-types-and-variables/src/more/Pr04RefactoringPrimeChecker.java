package more;

import java.util.Scanner;

public class Pr04RefactoringPrimeChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int lastInteger = Integer.parseInt(scanner.nextLine());
        for (int currentInteger = 2; currentInteger <= lastInteger; currentInteger++) {
            boolean isPrime = true;
            for (int divider = 2; divider < currentInteger; divider++) {
                if (currentInteger % divider == 0) {
                    isPrime = false;
                    break;
                }
            }
            System.out.printf("%d -> %b%n", currentInteger, isPrime);
        }
    }
}
