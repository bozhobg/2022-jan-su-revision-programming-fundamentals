void main() {
    String input = IO.readln();
    for (int i = input.length() - 1; i >= 0 ; i--) {
        IO.print(input.charAt(i));
    }
}