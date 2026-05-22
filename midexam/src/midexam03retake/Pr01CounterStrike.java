void main() {
    int energy = Integer.parseInt(IO.readln());
    int wins = 0;
    String input = IO.readln();

    while (!"End of battle".equals(input)) {
        int distanceNeeded = Integer.parseInt(input);

        if (energy >= distanceNeeded) {
            wins++;
            energy -= distanceNeeded;

            if (wins % 3 == 0) energy += wins;

        } else {
            IO.println("Not enough energy! Game ends with %d won battles and %d energy".formatted(wins, energy));
            return;
        }

        input = IO.readln();
    }

    IO.println("Won battles: %d. Energy left: %d".formatted(wins, energy));
}