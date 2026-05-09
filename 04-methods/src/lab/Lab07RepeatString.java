void main() {
    String input = IO.readln();
    int count = Integer.parseInt(IO.readln());

    IO.println(repeatString(input, count));
}

private String repeatString(String input, int count) {
    String result = "";

    for (int i = 0; i < count; i++) {
        result += input;
    }

    return result;
}