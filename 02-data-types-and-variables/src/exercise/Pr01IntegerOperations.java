void main() {
    int a = Integer.parseInt(IO.readln());
    int b = Integer.parseInt(IO.readln());
    int c = Integer.parseInt(IO.readln());
    int d = Integer.parseInt(IO.readln());

    IO.println(String.format("%d\n", (a + b) / c * d));
}