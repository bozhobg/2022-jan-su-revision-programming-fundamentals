void main() {
    int[] array = Arrays.stream(IO.readln().split(" "))
            .mapToInt(Integer::parseInt)
            .toArray();

//    new[n] = old[n] + old[n + 1]
//    new[n+1] = old[n + 1] + old[n + 2]
/*

    for (int i = array.length - 1; i > 0; i--) {
        int[] condensed = new int[array.length - 1];

        for (int j = 0; j < condensed.length; j++) {
            condensed[j] = array[j] + array[j + 1];
        }

        array = condensed;
    }
*/

    while (array.length > 1) {
        int[] condensed = new int[array.length - 1];

        for (int i = 0; i < condensed.length; i++) {
            condensed[i] = array[i] + array[i + 1];
        }

        array = condensed;
    }

    IO.println(array[0]);
}