void main() {
    int[] numbers = Arrays.stream(IO.readln().split(" "))
            .mapToInt(Integer::parseInt)
            .toArray();

    int sumEvens = 0;

    for (int number : numbers) {
        if (number % 2 == 0) sumEvens += number;
    }

    IO.println(sumEvens);
}