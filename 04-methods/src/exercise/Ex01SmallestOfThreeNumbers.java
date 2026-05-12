void main() {
    int a = Integer.parseInt(IO.readln());
    int b = Integer.parseInt(IO.readln());
    int c = Integer.parseInt(IO.readln());

    printMinInteger(a, b, c);
}

private void printMinInteger(int... values) {
    int min = Integer.MAX_VALUE;

    for (int e : values) {
        if (e < min) min = e;
    }

    IO.println(min);
}