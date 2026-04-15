void main() {
    final  String FORMATTER = "The number is divisible by %d";
    int number = Integer.parseInt(IO.readln());
    boolean isNotDivisible = false;
    int divisor = -1;
//    2, 3, 6, 7, 10
    if (number % 10 == 0) {
        divisor = 10;
    } else if (number % 7 == 0) {
        divisor = 7;
    } else if (number % 6 == 0) {
        divisor = 6;
    } else if (number % 3 == 0) {
        divisor = 3;
    } else if (number % 2 == 0) {
        divisor = 2;
    } else {
        isNotDivisible = true;
    }

    if (isNotDivisible) {
        IO.println("Not divisible");
    } else {
        System.out.printf(FORMATTER, divisor);
    }
}