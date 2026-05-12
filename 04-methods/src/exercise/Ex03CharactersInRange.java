void main() {
    char a = IO.readln().charAt(0);
    char b = IO.readln().charAt(0);

    char start;
    char end;

    if (a >= b) {
        start = b;
        end = a;
    } else {
        start = a;
        end = b;
    }

    printCharArray(getCharsInRange(start, end));
}

private void printCharArray(char[] chars) {
    for (char c : chars) {
        IO.print(c + " ");
    }
}

private char[] getCharsInRange(char start, char end) {
    char[] chars = new char[end - start - 1];
    for (int i = 0; i < chars.length; i++) {
        chars[i] = (char) (start + 1 + i);
    }

    return chars;
}