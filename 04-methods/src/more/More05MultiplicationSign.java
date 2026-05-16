void main() {
    boolean isPositive = true;

    for (int n = 0; n < 3; n++) {
        int number = Integer.parseInt(IO.readln());

        if (number == 0) {
            IO.println("zero");
            return;
        }

        isPositive = reassign(number, isPositive);
    }

    IO.println(isPositive ? "positive" : "negative");
}

private boolean reassign(int number, boolean isPositive) {
    return (number > 0 && isPositive) || (number < 0 && !isPositive);
}