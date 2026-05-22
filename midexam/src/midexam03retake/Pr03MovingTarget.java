void main() {
    int[] targets = Arrays.stream(IO.readln().split(" "))
            .mapToInt(Integer::parseInt)
            .toArray();
    String input = IO.readln();

    while (!"End".equals(input)) {
        String[] commands = input.split(" ");

        switch (commands[0]) {
            case "Shoot":
//                Shoot {index} {power}
                targets = shootTarget(targets, Integer.parseInt(commands[1]), Integer.parseInt(commands[2]));
                break;
            case "Add":
//                Add {index} {value}
                targets = addTarget(targets, Integer.parseInt(commands[1]), Integer.parseInt(commands[2]));
                break;
            case "Strike":
//                Strike {index} {radius}
                targets = strikeTargets(targets, Integer.parseInt(commands[1]), Integer.parseInt(commands[2]));
                break;
        }

        input = IO.readln();
    }

    printTargets(targets);
}

private void printTargets(int[] targets) {
    IO.println(
            Arrays.stream(targets)
                    .mapToObj(String::valueOf)
                    .collect(Collectors.joining("|"))
    );
}

private int[] strikeTargets(int[] targets, int index, int radius) {
//    [0, 1, 2, 3, 4] => 2 at 2 => start = 0, end = 4 => []
    int start = index - radius;
    int end = index + radius;

    if (!isIndexValid(targets, start) || !isIndexValid(targets, end)) {
        IO.println("Strike missed!");
        return targets;
    }

    return removeInRange(targets, start, end);
}

private int[] addTarget(int[] targets, int index, int value) {
    if (!isIndexValid(targets, index)) {
        IO.println("Invalid placement!");
        return targets;
    }

    return addAtIndex(targets, index, value);
}

private int[] addAtIndex(int[] targets, int index, int value) {
    int[] newTargets = new int[targets.length + 1];

    for (int i = 0; i < targets.length; i++) {
        if (i < index) newTargets[i] = targets[i];
        else if (i == index) newTargets[i] = value;
        else newTargets[i + 1] = targets[i];
    }

    return newTargets;
}

private int[] shootTarget(int[] targets, int index, int power) {
    if (!isIndexValid(targets, index)) return targets;

    if (targets[index] <= power) {
        return removeInRange(targets, index, index);
    } else {
        targets[index] -= power;
        return targets;
    }
}

private boolean isIndexValid(int[] targets, int index) {
    return 0 <= index && index < targets.length;
}

private int[] removeInRange(int[] targets, int start, int end) {
    int offset = end - start + 1;
    int[] newTargets = new int[targets.length - offset];

//  [0,1,2,3,4,5,] => 3 to 4 => [0,1,2,5]
    for (int i = 0; i < targets.length; i++) {
        if (i < start) newTargets[i] = targets[i];
        if (i > end) newTargets[i - offset] = targets[i];
    }

    return newTargets;
}
