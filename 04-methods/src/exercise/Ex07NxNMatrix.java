void main() {
    int n = Integer.parseInt(IO.readln());
    printMatrix(n);
}

private void printMatrix(int n) {
    for (int i = 0; i < n; i++) {
        printMatrixRow(n);
    }
}

private void printMatrixRow(int n) {
    for (int i = 0; i < n; i++) {
        IO.print(n + " ");
    }
    IO.println();
}