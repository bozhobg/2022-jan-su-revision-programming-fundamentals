void main() {
//    a b c d e -> e d c b a
//    -1 hi ho w -> w ho hi -1
//    switch places
//    size 10 / 2 = 5 => i = [0, 4] r = 10 - [0, 4]

    String[] array = IO.readln().split(" ");
    int arraySize = array.length;

    for (int i = 0; i < arraySize / 2; i++) {
        String temp;
        temp = array[i];
        array[i] = array[arraySize - 1 - i];
        array[arraySize - 1 - i] = temp;
    }

    IO.println(String.join(" ", array));
}