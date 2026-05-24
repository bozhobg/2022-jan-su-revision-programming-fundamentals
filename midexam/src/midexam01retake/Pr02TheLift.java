void main() {
    final int WAGON_MAX = 4;
    int queue = Integer.parseInt(IO.readln());
    int[] lift = Arrays.stream(IO.readln().split(" "))
            .mapToInt(Integer::parseInt)
            .toArray();

    for (int w = 0; w < lift.length; w++) {
        int free = WAGON_MAX - lift[w];

        if (free > queue) {
            lift[w] += queue;
            queue = 0;
            IO.println("The lift has empty spots!");
            break;
        }

        lift[w] += free;
        queue -= free;

        if (w == lift.length - 1 && queue > 0) IO.println("There isn't enough space! %d people in a queue!".formatted(queue));
    }

    IO.println(Arrays.stream(lift).mapToObj(String::valueOf).collect(Collectors.joining(" ")));
}