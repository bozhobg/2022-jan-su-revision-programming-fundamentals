void main() {
    int number = Integer.parseInt(IO.readln("Number: "));
    int times = Integer.parseInt(IO.readln("Times: "));
    int multiplier = 1;

    do {
        IO.println(String.format(
                "%d * %d = %d", number, multiplier, number * multiplier
        ));
    } while (++multiplier <= times);
}
