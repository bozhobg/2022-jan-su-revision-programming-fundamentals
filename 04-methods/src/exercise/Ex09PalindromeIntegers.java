private final Scanner SCANNER = new Scanner(System.in);

void main() {
    String input = SCANNER.nextLine();

    while (!"END".equals(input)) {
        int number = Integer.parseInt(input);

        IO.println(isNumberPalindrome(number));

        input = SCANNER.nextLine();
    }
}

private boolean isNumberPalindrome(int number) {
//    0 1 2 3 4
//    length 5 / 2
//    0 1 2 3
//    length 4 / 2

    int[] numberAsArr = parseDigitsToArray(number);
    int length = numberAsArr.length;

    for (int d = 0; d <= length / 2 - 1; d++) {
        if (numberAsArr[d] != numberAsArr[length - 1 - d]) return false;
    }

    return true;
}

private int[] parseDigitsToArray(int number) {
    int n = getDecimalLength(number);
    int[] numberAsArr = new int[getDecimalLength(number)];

    for (int d = numberAsArr.length - 1; d >= 0; d--) {
        numberAsArr[d] = number % 10;
        number /= 10;
    }

    return numberAsArr;
}

private int getDecimalLength(int number) {
    int l = 0;
    while (number != 0) {
        number /= 10;
        l++;
    }
    return l;
}