void main() {
    final String FORMATTER_IDENTICAL = "Arrays are identical. Sum: %d";
    final String FORMATTER_NOT_IDENTICAL = "Arrays are not identical. Found difference at %d index.";

    int[] firstArr = Arrays.stream(IO.readln().split(" "))
            .mapToInt(Integer::parseInt)
            .toArray();
    int[] secondArr = Arrays.stream(IO.readln().split(" "))
            .mapToInt(Integer::parseInt)
            .toArray();

    int sum = 0;
    int diffIndex;

    for (int i = 0; i < firstArr.length; i++) {
        if (firstArr[i] == secondArr[i]) {
            sum += firstArr[i];
        } else {
            diffIndex = i;
            System.out.printf(FORMATTER_NOT_IDENTICAL, diffIndex);
            return;
        }
    }

    System.out.printf(FORMATTER_IDENTICAL, sum);
}