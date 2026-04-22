void main() {
    int n = Integer.parseInt(IO.readln());
    int sum = 0;
    for (int i = 0; i < n; i++) {
        char c = IO.readln().charAt(0);
        sum += c;
    }

    IO.println("The sum equals: " + sum);
}