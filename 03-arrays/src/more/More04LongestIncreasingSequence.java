void main() {
    int[] numbers = Arrays.stream(IO.readln().split(" "))
            .mapToInt(Integer::parseInt)
            .toArray();

    int[] lengthAtIndex = new int[numbers.length];
    int[] prevIndices = new int[numbers.length];

    /*
    7 3 5 8 -1 0 6 7
    3 5 6 7
    */

    for (int i = 0; i < numbers.length; i++) {
        prevIndices[i] = -1;
        lengthAtIndex[i] = 1;

        for (int l = 0; l < i; l++) {
            if (numbers[l] < numbers[i] && lengthAtIndex[i] <= lengthAtIndex[l]) {
                prevIndices[i] = l;
                lengthAtIndex[i] = lengthAtIndex[l] + 1;
            }
        }
    }

    int maxLength = -1;
    int maxLengthIndex = -1;
    for (int m = 0; m < numbers.length; m++) {
        int length = lengthAtIndex[m];
        if (length > maxLength) {
            maxLength = length;
            maxLengthIndex = m;
        }
    }

    int[] lis = new int[maxLength];
    int prevIndex = maxLengthIndex;
    for (int i = lis.length - 1; i >= 0; i--) {
        lis[i] = numbers[prevIndex];
        prevIndex = prevIndices[prevIndex];
    }

    IO.println(Arrays.stream(lis)
            .mapToObj(String::valueOf)
            .collect(Collectors.joining(" ")));
}