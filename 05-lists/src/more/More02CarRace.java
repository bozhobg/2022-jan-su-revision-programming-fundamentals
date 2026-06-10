void main() {
//    always odd length, numbers => floating nums?
//    29 13 9 0 13 0 21 0 14 82 12

    int[] numbers = Arrays.stream(IO.readln().split(" "))
            .mapToInt(Integer::parseInt)
            .toArray();
    int mid = numbers.length / 2;
    double leftSum = 0;
    double rightSum = 0;

//    for (int i = 0; i < mid; i++) : numbers[i] -> numbers[numbers.length -1 - i]
    for (int l = 0, r = numbers.length - 1; l < mid && r > mid; l++, r--) {
        if (numbers[l] == 0) leftSum *= 0.8;
        else leftSum += numbers[l];

        if (numbers[r] == 0) rightSum *= 0.8;
        else rightSum += numbers[r];
    }

    String formatter = "The winner is %s with time: %.1f";
    String output = leftSum < rightSum ?
            formatter.formatted("left", leftSum) : formatter.formatted("right", rightSum);
    IO.println(output);
}