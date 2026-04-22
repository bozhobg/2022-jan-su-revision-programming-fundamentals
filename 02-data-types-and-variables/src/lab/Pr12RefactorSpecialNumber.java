void main() {
    Scanner scanner = new Scanner(System.in);
    int number = Integer.parseInt(scanner.nextLine());

    for (int currentNumber = 1; currentNumber <= number; currentNumber++) {
        int digitsSum = 0;
        int workNumber = currentNumber;

        while (workNumber > 0) {
            digitsSum += workNumber % 10;
            workNumber /= 10;
        }

        boolean isSpecial = (digitsSum == 5) || (digitsSum == 7) || (digitsSum == 11);
        System.out.printf("%d -> %b%n", currentNumber, isSpecial);
    }

}
