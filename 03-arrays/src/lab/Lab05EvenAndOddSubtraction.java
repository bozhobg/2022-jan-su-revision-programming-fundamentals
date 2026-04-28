void main() {
    int[] arr = Arrays.stream(IO.readln().split(" "))
            .mapToInt(Integer::parseInt)
            .toArray();

    int sumEven = 0;
    int sumOdd = 0;

    for (int num : arr) {
        if (num % 2 == 0) {
            sumEven += num;
        } else {
            sumOdd += num;
        }
    }

    IO.println(sumEven - sumOdd);
}