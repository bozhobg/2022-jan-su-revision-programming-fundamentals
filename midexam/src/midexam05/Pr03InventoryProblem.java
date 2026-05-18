void main() {
    String[] inventory = IO.readln().split(", ");
    String input = IO.readln();

    while (!"Craft!".equals(input)) {
        String[] command = input.split(" - ");

        switch (command[0]) {
            case "Collect":
                inventory = collectItem(inventory, command[1]);
                break;

            case "Drop":
                inventory = dropItem(inventory, command[1]);
                break;

            case "Combine Items":
                inventory = combineItems(inventory, command[1]);
                break;

            case "Renew":
                inventory = renewItem(inventory, command[1]);
                break;
        }

        input = IO.readln();
    }

    IO.println(String.join(", ", inventory));
}

private String[] renewItem(String[] inventory, String item) {
    int index = findElementIndex(inventory, item);
    if (index == -1) return inventory;

    for (int i = index; i < inventory.length - 1; i++) {
        inventory[i] = inventory[i + 1];
    }

    inventory[inventory.length - 1] = item;

    return inventory;
}

private String[] combineItems(String[] inventory, String command) {
    String[] items = command.split(":");
    String oldItem = items[0], newItem = items[1];
    int oldIndex = findElementIndex(inventory, oldItem);
    if (oldIndex == -1) return inventory;
    String[] newInventory = new String[inventory.length + 1];

    for (int i = 0; i < newInventory.length; i++) {
        if (i <= oldIndex) newInventory[i] = inventory[i];
        if (i == oldIndex + 1) newInventory[i] = newItem;
        if (i > oldIndex + 1) newInventory[i] = inventory[i -1];
    }

    return newInventory;
}

private String[] dropItem(String[] inventory, String item) {
    int index = findElementIndex(inventory, item);
    if (index == -1) return inventory;
    String[] newInventory = new String[inventory.length - 1];

    for (int i = 0; i < inventory.length; i++) {
        if (i < index) newInventory[i] = inventory[i];
        if (i > index) newInventory[i - 1] = inventory[i];
    }

    return newInventory;
}

private String[] collectItem(String[] inventory, String item) {
    if (findElementIndex(inventory, item) != -1) return inventory;
    String[] newInventory = new String[inventory.length + 1];

    for (int i = 0; i < inventory.length; i++) newInventory[i] = inventory[i];

    newInventory[newInventory.length - 1] = item;
    return newInventory;
}

private int findElementIndex(String[] inventory, String item) {
    for (int i = 0; i < inventory.length; i++) if (item.equals(inventory[i])) return i;

    return -1;
}