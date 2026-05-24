void main() {
    int[] array = Arrays.stream(IO.readln().split(" "))
            .mapToInt(Integer::parseInt)
            .toArray();
    String input = IO.readln();

    while (!"end".equals(input)) {
        String[] commands = input.split(" ");

        switch (commands[0]) {
            case "swap":
//                swap {index1} {index2}
                swapElementsByIndex(array, Integer.parseInt(commands[1]), Integer.parseInt(commands[2]));
                break;
            case "multiply":
//                multiply {index1} {index2} -> result saved at index1
                multiplyElementsByIndex(array, Integer.parseInt(commands[1]), Integer.parseInt(commands[2]));
                break;
            case "decrease":
                decreaseElementsInArray(array, 1);
                break;
        }

        input = IO.readln();
    }

    IO.println(Arrays.stream(array)
            .mapToObj(String::valueOf)
            .collect(Collectors.joining(", ")));
}

private void decreaseElementsInArray(int[] array, int value) {
    for (int i = 0; i < array.length; i++) {
        array[i] -= value;
    }
}

private void multiplyElementsByIndex(int[] array, int index1, int index2) {
    array[index1] *= array[index2];
}

private void swapElementsByIndex(int[] array, int index1, int index2) {
    int temp = array[index1];
    array[index1] = array[index2];
    array[index2] = temp;
}