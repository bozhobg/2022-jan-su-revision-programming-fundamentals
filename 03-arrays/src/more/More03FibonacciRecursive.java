void main() {
    int number = Integer.parseInt(IO.readln());

    final long startTime = System.currentTimeMillis();
    IO.println(fib(number));
    final long endTime = System.currentTimeMillis();

    IO.println("=== Execution time: " + (endTime - startTime) + " ===");
//    fib(50) -> 26240 ms
//    fib(45) -> 3197 ms
}

private int fib(int n) {
    if (n == 1 || n == 2) return 1;

    return fib(n - 1) + fib(n - 2);
}