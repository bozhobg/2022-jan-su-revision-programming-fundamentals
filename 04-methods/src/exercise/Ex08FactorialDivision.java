void main() {
    int a = Integer.parseInt(IO.readln());
    int b = Integer.parseInt(IO.readln());

    printDivision(getFactorial(a), getFactorial(b));
}

private int getFactorial(int number) {
    int factorial = 1;

    for (int f = 1; f <= number; f++) {
        factorial *= f;
    }

    return factorial;
}

private void printDivision(int a, int b) {
    BigDecimal bdA = new BigDecimal(a);
    BigDecimal bdB = new BigDecimal(b);

    IO.println(new DecimalFormat("#.00").format(bdA.divide(bdB)));
}