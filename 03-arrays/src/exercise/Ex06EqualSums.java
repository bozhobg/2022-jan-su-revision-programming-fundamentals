void main() {
    int[] array = Arrays.stream(IO.readln().split(" "))
            .mapToInt(Integer::parseInt)
            .toArray();

    boolean isEqualsIndex = false;
    String equalsIndices = "";

    for (int i = 0; i < array.length; i++) {
        int leftSum = 0;
        int rightSum = 0;

        for (int b = i - 1; b >= 0; b--) {
            leftSum += array[b];
        }

        for (int f = i + 1; f < array.length; f++) {
            rightSum += array[f];
        }

        if (leftSum == rightSum) {
            isEqualsIndex = true;
            equalsIndices += i + " ";
        }
    }

    if (!isEqualsIndex) IO.println("no");
    else IO.println(equalsIndices);
}