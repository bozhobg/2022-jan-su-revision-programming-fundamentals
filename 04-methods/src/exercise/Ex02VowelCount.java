void main() {
    String input = IO.readln();

    printVowelCount(input);
}

private void printVowelCount(String input) {
    int count = 0;

    for (char c : input.toLowerCase().toCharArray()) {
        if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u' || c == 'y') count++;
    }

    IO.println(count);
}