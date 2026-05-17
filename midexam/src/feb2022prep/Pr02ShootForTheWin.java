void main() {
    int[] targets = Arrays.stream(IO.readln().split(" "))
            .mapToInt(Integer::parseInt)
            .toArray();

    String input = IO.readln();

    while (!"End".equals(input)) {
        int index = Integer.parseInt(input);
        shootTarget(targets, index);

        input = IO.readln();
    }

    printResult(targets);
}

private void printResult(int[] targets) {
    int shotCounter = 0;
    String formatted = "";

    for (int t = 0; t < targets.length; t++) {
        formatted += targets[t];
        if (targets.length - 1 > t) formatted += " ";

        if (targets[t] == -1) shotCounter++;
    }

    IO.println(String.format("Shot targets: %d -> %s", shotCounter, formatted));
}

private void shootTarget(int[] targets, int index) {
    if (index < 0 || targets.length <= index || targets[index] == -1) return;

    int shotValue = targets[index];
    targets[index] = -1;

    for (int t = 0; t < targets.length; t++) {
        if (targets[t] == -1) continue;
        if (shotValue < targets[t]) targets[t] -= shotValue;
        else targets[t] += shotValue;
    }
}