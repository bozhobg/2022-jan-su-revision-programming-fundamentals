private static final String FORMATTER = "%d X %d = %d\n";

void main() {
    int number = Integer.parseInt(IO.readln());
    int multiplier = Integer.parseInt(IO.readln());

    if (multiplier > 10) {
        System.out.printf(FORMATTER, number, multiplier, number * multiplier);
    } else {
        while (multiplier <= 10) {
            System.out.printf(FORMATTER, number, multiplier, number * multiplier);
            multiplier++;
        }
    }
}