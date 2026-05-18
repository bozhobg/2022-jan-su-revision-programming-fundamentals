void main() {
    int[] status = Arrays.stream(IO.readln().split(">"))
            .mapToInt(Integer::parseInt)
            .toArray();
    int[] warship = Arrays.stream(IO.readln().split(">"))
            .mapToInt(Integer::parseInt)
            .toArray();
    int maxHealth = Integer.parseInt(IO.readln());
    String input = IO.readln();

    while (!"Retire".equals(input)) {
        String[] command = input.split(" ");

        switch (command[0]) {
            case "Fire":
                int attackIndex = Integer.parseInt(command[1]);
                int attackDamage = Integer.parseInt(command[2]);

                if (hasAttackWon(warship, attackIndex, attackDamage)) {
                    IO.println("You won! The enemy ship has sunken.");
                    return;
                }
                break;

            case "Defend":
                int startIndex = Integer.parseInt(command[1]);
                int endIndex = Integer.parseInt(command[2]);
                int defendDamage = Integer.parseInt(command[3]);

                if (!hasDefended(status, startIndex, endIndex, defendDamage)) {
                    IO.println("You lost! The pirate ship has sunken.");
                    return;
                }

                break;

            case "Repair":
//                Repair {index} {health}
                int repairIndex = Integer.parseInt(command[1]);
                int health = Integer.parseInt(command[2]);
                repair(status, repairIndex, health, maxHealth);
                break;

            case "Status":
                printSectionsCountNeedingRepair(status, maxHealth);
                break;
        }

        input = IO.readln();
    }

    IO.println(String.format(
            "Pirate ship status: %d\n" +
                    "Warship status: %d\n"
            , calculateSum(status), calculateSum(warship)
    ));
}

private int calculateSum(int[] ship) {
    int sum = 0;
    for (int s : ship) sum += s;
    return sum;
}

private void printSectionsCountNeedingRepair(int[] status, int maxHealth) {
    int repairCount = 0;

    for (int s : status) if (1d * s / maxHealth < 0.2) repairCount++;

    IO.println("%d sections need repair.".formatted(repairCount));
}

private void repair(int[] status, int repairIndex, int health, int maxHealth) {
    if (repairIndex < 0 || status.length <= repairIndex) return;

    status[repairIndex] += health;

    if (status[repairIndex] > maxHealth) status[repairIndex] = maxHealth;
}

private boolean hasDefended(int[] status, int startIndex, int endIndex, int damage) {
    if (startIndex < 0 || status.length <= startIndex || endIndex < 0 || status.length <= endIndex) return true;

    for (int i = startIndex; i <= endIndex; i++) {
        status[i] -= damage;
        if (status[i] <= 0) return false;
    }

    return true;
}

private boolean hasAttackWon(int[] warship, int index, int damage) {
    if (index < 0 || warship.length <= index) return false;
    warship[index] = warship[index] - damage;

    return warship[index] <= 0;
}