private int[] mem;

void main() {
    int number = Integer.parseInt(IO.readln());
    mem = new int[number];

    final long startTime = System.currentTimeMillis();
    IO.println(fib(number));
    final long endTime = System.currentTimeMillis();



    IO.println("=== Execution time: " + (endTime - startTime) + " ===");

    //    fib(45) = 1134903170 -> 0 ms
}

private int fib(int n) {
    if (n == 1 || n == 2) {
        return mem[n - 1] = 1;
    }

    if (mem[n - 1] != 0) {
        return mem[n - 1];
    } else {
        return mem[n - 1] = fib(n -1) + fib(n - 2);
    }
}
