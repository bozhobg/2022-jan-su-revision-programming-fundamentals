void main() {
    String[] groceries = IO.readln().split("!");
    String input = IO.readln();

    while (!"Go Shopping!".equals(input)) {
        String[] command = input.split(" ");

        switch (command[0]) {
            case "Urgent":
                groceries = addUrgent(groceries, command[1]);
                break;
            case "Unnecessary":
                groceries = removeItem(groceries, command[1]);
                break;
            case "Correct":
                correctItem(groceries, command[1], command[2]);
                break;
            case "Rearrange":
                rearrange(groceries, command[1]);
                break;
        }

        input = IO.readln();
    }

    IO.println(String.join(", ", groceries));
}

private void rearrange(String[] groceries, String item) {
    int index = findItemIndex(groceries, item);
    if (index == -1) return;

    for (int i = index; i < groceries.length - 1; i++) groceries[i] = groceries[i - 1];

    groceries[groceries.length - 1] = item;
}

private void correctItem(String[] groceries, String oldItem, String newItem) {
    int oldIndex = findItemIndex(groceries, oldItem);
    if (oldIndex == -1) return;
    groceries[oldIndex] = newItem;
}

private String[] removeItem(String[] groceries, String item) {
    int itemIndex = findItemIndex(groceries, item);
    if (itemIndex == -1) return groceries;
    String[] newList = new String[groceries.length - 1];

    for (int i = 0; i < newList.length; i++) {
        if (i < itemIndex) newList[i] = groceries[i];
        if (i >= itemIndex) newList[i] = groceries[i + 1];
    }

    return newList;
}

private String[] addUrgent(String[] groceries, String item) {
    int foundIndex = findItemIndex(groceries, item);
    if (foundIndex != -1) return groceries;

    String[] newList = new String[groceries.length + 1];
    for (int i = 1; i < newList.length; i++) newList[i] = groceries[i - 1];
    newList[newList.length -1] = item;

    return newList;
}


private int findItemIndex(String[] groceries, String item) {
    for (int i = 0; i < groceries.length; i++) if (groceries[i].equals(item)) return i;
    return -1;
}