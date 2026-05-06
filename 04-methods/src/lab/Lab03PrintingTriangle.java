void main() {
    int n = Integer.parseInt(IO.readln());

    for (int i = 1; i <= n; i++) {
        printLine(1, i);
    }

    for (int i = n -1; i >= 1; i--) {
        printLine(1, i);
    }
}

void printLine(int start, int end) {
    for (int i = start; i <= end; i++) {
        IO.print(i + " ");
    }
    IO.println();
}