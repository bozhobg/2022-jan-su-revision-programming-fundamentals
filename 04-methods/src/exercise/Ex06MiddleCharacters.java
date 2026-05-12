void main() {
    String input = IO.readln();

    printMiddlePart(input);
}

private void printMiddlePart(String input) {
    int length = input.length();
    boolean isEvenLength = length % 2 == 0;

    if (isEvenLength) {
        IO.println("" + input.charAt(length / 2 - 1) + input.charAt(length /2));
    } else {
        IO.println(input.charAt(length / 2));
    }
}