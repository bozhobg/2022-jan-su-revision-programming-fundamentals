void main() {
    printSign(Integer.parseInt(IO.readln()));
}

private void printSign(int number) {
    String formatter = "The number " + number + " is %s.";
    if (number > 0) {
        System.out.printf(formatter, "positive");
    } else if (number < 0) {
        System.out.printf(formatter, "negative");
    } else {
        System.out.printf(formatter, "zero");
    }
}