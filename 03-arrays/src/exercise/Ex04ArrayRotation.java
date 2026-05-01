void main() {
    int[] array = Arrays.stream(IO.readln().split(" "))
            .mapToInt(Integer::parseInt)
            .toArray();
    int rotations = Integer.parseInt(IO.readln()) % array.length;

    for (int r = 0; r < rotations; r++) {
        int firstElement = array[0];

        for (int i = 0; i < array.length - 1; i++) {
            array[i] = array[i + 1];
        }

        array[array.length - 1] = firstElement;
    }

    IO.readln(Arrays.stream(array)
            .mapToObj(String::valueOf)
            .collect(Collectors.joining(" " )));
}