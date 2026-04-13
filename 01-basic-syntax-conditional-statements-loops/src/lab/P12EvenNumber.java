void main() {
    int number = Integer.parseInt(IO.readln());

    while (number % 2 != 0) {
        IO.println("Please write an even number!");
        number = Integer.parseInt(IO.readln());
    }

    if (number < 0) number = number * (-1);
    IO.println("The number is: " + number);
}
