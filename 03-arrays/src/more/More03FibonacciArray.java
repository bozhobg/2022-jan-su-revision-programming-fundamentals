void main() {
    int fibNumber = Integer.parseInt(IO.readln());

    final long startTime = System.currentTimeMillis();

    int[] fibArray = new int[fibNumber];
    for (int i = 0; i < fibNumber; i++) {
        if (i == 0 || i == 1) {
            fibArray[i] = 1;
            continue;
        }

        fibArray[i] = fibArray[i - 1] + fibArray[i - 2];
    }

    IO.println(fibArray[fibArray.length - 1]);
    final long endTime = System.currentTimeMillis();

    IO.println("=== Execution time: " + (endTime - startTime) + " ===");
//    TODO: check overflow
//    fib(50) -> int value overflows
//    fib(45) = 1134903170 -> 0
}