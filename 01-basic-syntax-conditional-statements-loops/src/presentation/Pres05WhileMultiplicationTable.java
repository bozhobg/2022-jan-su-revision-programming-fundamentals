void main() {
    String input = IO.readln("Enter number: ");
    int number = Integer.parseInt(input);
    int multiplier = 1;

    while (multiplier <= 10) {
        IO.println("%d * %d = %d%n".formatted(multiplier, number, number * multiplier++));
    }
}