void main() {
    int startNumber = Integer.parseInt(IO.readln());
    int endNumber = Integer.parseInt(IO.readln());

    int sum = 0;

    for (int i = startNumber; i <= endNumber; i++) {
        sum += i;
        IO.print(i + " ");
//        use of break; ...
    }

    System.out.printf("%nSum: %d", sum);
}