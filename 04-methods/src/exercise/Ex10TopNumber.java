void main() {
    /*
    Its sum of digits is divisible by 8, e.g. 8, 16, 88.
    Holds at least one odd digit, e.g. 232, 707, 87578.
    */

    int number = Integer.parseInt(IO.readln());

    printTopNumbers(number);
}

private void printTopNumbers(int number) {
    for (int n = 1; n <= number; n++) {
        if (isDigitSumDivisibleByEightAndHasOddDigit(n)) IO.println(n);
    }
}

private boolean isDigitSumDivisibleByEightAndHasOddDigit(int n) {
    int sum = 0;
    boolean hasOddDigit = false;

    while (n !=0) {
        int digit = n % 10;

        if (!hasOddDigit && digit % 2 != 0) hasOddDigit = true;

        sum += digit;
        n /= 10;
    }

    return sum % 8 == 0 && hasOddDigit;
}