void main() {
    int[] houses = Arrays.stream(IO.readln().split("@"))
            .mapToInt(Integer::parseInt)
            .toArray();

    int cupidPosition = 0;
    String input = IO.readln();

    while (!"Love!".equals(input)) {
        int distance = Integer.parseInt(input.split(" ")[1]);
        cupidPosition = jumpToHouse(houses, distance, cupidPosition);

        input = IO.readln();
    }

    IO.println("Cupid's last position was %d.".formatted(cupidPosition));
    printIfMissionSuccessful(houses);
}

private void printIfMissionSuccessful(int[] houses) {
    int failedCount = houses.length;

    for (int h : houses) if (h == 0) failedCount--;

    if (failedCount == 0) IO.println("Mission was successful.");
    else IO.println("Cupid has failed %d places.".formatted(failedCount));
}

private int jumpToHouse(int[] houses, int distance, int cupidPosition) {
    if (cupidPosition + distance >= houses.length) {
        cupidPosition = 0;
    } else {
        cupidPosition += distance;
    }

    if (houses[cupidPosition] == 0) {
        IO.println(String.format("Place %d already had Valentine's day.", cupidPosition));
        return cupidPosition;
    }

    houses[cupidPosition] -= 2;
    if (houses[cupidPosition] == 0) IO.println(String.format("Place %d has Valentine's day.", cupidPosition));

    return cupidPosition;
}