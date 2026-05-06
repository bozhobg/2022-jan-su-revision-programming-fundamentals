void main() {
    int fieldSize = Integer.parseInt(IO.readln());
    int[] field = new int[fieldSize];

    int[] ladybugIndices = Arrays.stream(IO.readln().split(" "))
            .mapToInt(Integer::parseInt)
            .toArray();

    for (int index : ladybugIndices) {
        if (0 <= index && index < fieldSize) field[index] = 1;
    }

//    IO.println("===== Initial state: =====");
//    IO.println(Arrays.stream(field).mapToObj(String::valueOf).collect(Collectors.joining(" ")));
//    IO.println("===== Transient states: =====");

    String input = IO.readln();

    while (!"end".equals(input)) {
        String[] data = input.split(" ");
        int fromIndex = Integer.parseInt(data[0]);
        String direction = data[1];
        int distance = Integer.parseInt(data[2]);

        if (0 <= fromIndex && fromIndex < fieldSize && field[fromIndex] == 1) {
            int nextIndex = fromIndex;

            while (0 <= nextIndex && nextIndex < fieldSize && field[nextIndex] == 1) {
                switch (direction) {
                    case "left":
                        nextIndex -= distance;
                        break;
                    case "right":
                        nextIndex += distance;
                        break;
                }
            }

            field[fromIndex] = 0;

            if (0 <= nextIndex && nextIndex < fieldSize && field[nextIndex] == 0) {
                field[nextIndex] = 1;
            }
        }

//        IO.println(Arrays.stream(field).mapToObj(String::valueOf).collect(Collectors.joining(" ")));

        input = IO.readln();
    }

//    IO.println("===== Final state: =====");
    IO.println(Arrays.stream(field)
            .mapToObj(String::valueOf)
            .collect(Collectors.joining(" ")));
}