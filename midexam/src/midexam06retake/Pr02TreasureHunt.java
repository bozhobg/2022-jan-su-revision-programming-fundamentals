//  TODO: Research in-depth: cannot reassigned array to a different reference (array)
//   when passed to another method (old reference remains)
//   e.g. loot = updated (inside a called method with loot param)

void main() {
    String[] loot = IO.readln().split("\\|");
    String input = IO.readln();

    while (!"Yohoho!".equals(input)) {
        String[] commands = input.split(" ");

        switch (commands[0]) {
            case "Loot":
                loot = loot(loot, commands);
                break;
            case "Drop":
                drop(loot, Integer.parseInt(commands[1]));
                break;
            case "Steal":
                loot = steal(loot, Integer.parseInt(commands[1]));
                break;
        }

        input = IO.readln();
    }

    if (loot.length != 0) IO.println("Average treasure gain: %.2f pirate credits.".formatted(calculateTreasureGain(loot)));
    else IO.println("Failed treasure hunt.");
}

private double calculateTreasureGain(String[] loot) {
    int totalLength = 0;
    for (String l : loot) {
        totalLength += l.length();
    }
    return 1d * totalLength / loot.length;
}

private String[] steal(String[] loot, int count) {
    if (count > loot.length) count = loot.length;
    String[] stolen = new String[count];
    String[] updated = new String[loot.length - count];

    for (int i = 0; i < loot.length; i++) {
        if (i < loot.length - count) updated[i] = loot[i];
        if (i >= loot.length - count) stolen[i - loot.length + count] = loot[i];
//        5 - 3 = 2
    }

    IO.println(String.join(", ", stolen));
    return updated;
}

private void drop(String[] loot, int index) {
//    remove at index and add to the end of the array (not simple exchange)
    if (index < 0 || loot.length <= index) return;
    String temp = loot[index];
    for (int i = index; i < loot.length - 1; i++) loot[i] = loot[i + 1];
    loot[loot.length -1] = temp;
}

private String[] loot(String[] loot, String[] commands) {
//    Loot {item1} {item2}…{itemn}
    int newItemsCount = 0;
    String[] items = new String[commands.length - 1];
    boolean[] areItemNew = new boolean[commands.length - 1];

    for (int i = 1; i < commands.length; i++) {
        String item = commands[i];
        items[i - 1] = item;
        boolean isNew = true;

        for (String l : loot) {
            if (l.equals(item)) {
                isNew = false;
                break;
            }
        }

        if (isNew) {
            newItemsCount++;
        }

        areItemNew[i - 1] = isNew;
    }

    return updateLoot(loot, items, areItemNew, newItemsCount);
}

private String[] updateLoot(String[] loot, String[] items, boolean[] areItemNew, int newItemsCount) {
    String[] updated = new String[loot.length + newItemsCount];
    int updatedIndex = 0;

    for (int i = 0; i < items.length; i++) {
        if (areItemNew[i]) updated[updatedIndex++] = items[i];
    }

    for (int i = updatedIndex; i < updated.length; i++) {
        updated[i] = loot[i - updatedIndex];
    }

    return updated;
}