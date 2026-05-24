void main() {
    int[] array = Arrays.stream(IO.readln().split(" "))
            .mapToInt(Integer::parseInt)
            .toArray();
    int[] firstFiveThanAverageArray = findThanAverageArray(array, findAverage(array), false);

    if (firstFiveThanAverageArray.length == 0) {
        IO.println("No");
    } else {
        IO.println(Arrays.stream(firstFiveThanAverageArray)
                .mapToObj(String::valueOf)
                .collect(Collectors.joining(" ")));
    }
}

private int[] findThanAverageArray(int[] array, double average, boolean isLess) {
    int thanCount = 0;
    boolean[] isThanArray = new boolean[array.length];

    for (int i = 0; i < array.length; i++) {
        if (isLess && average > array[i]) {
            isThanArray[i] = true;
            thanCount++;
        }

        if (!isLess && array[i] > average) {
            isThanArray[i] = true;
            thanCount++;
        }
    }

    return getFirstFiveArray(getThanAverageSortedArray(array, isThanArray, thanCount));
}

private int[] getThanAverageSortedArray(int[] array, boolean[] isThan, int thanCount) {
    int[] thanAverageArray = new int[thanCount];

    for (int i = 0, l = 0; i < array.length && l < thanCount; i++) {
        if (isThan[i]) {
            thanAverageArray[l] = array[i];
            l++;
        }
    }

    sortDescending(thanAverageArray);

    return thanAverageArray;
}

private double findAverage(int[] array) {
    double sum = 0d;
    for (int e : array) sum += e;
    return sum / array.length;
}

private int[] getFirstFiveArray(int[] array) {
    if (array.length < 5) return array;
    int[] firstFiveArray = new int[5];

    for (int i = 0; i < firstFiveArray.length; i++) firstFiveArray[i] = array[i];

    return firstFiveArray;
}

private void sortDescending(int[] array) {
    for (int p = 0; p < array.length - 1; p++) {
        int max = array[p];
        int maxIndex = p;

        for (int n = p + 1; n < array.length; n++) {
            if (array[n] > max) {
                max = array[n];
                maxIndex = n;
            }
        }

        array[maxIndex] = array[p];
        array[p] = max;
    }
}