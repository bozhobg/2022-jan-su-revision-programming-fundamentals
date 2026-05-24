void main() {
    String[] elements = IO.readln().split(" ");
    int movesCounter = 0;
    String input = IO.readln();

    while (!"end".equals(input)) {
        movesCounter++;

        int[] indices = Arrays.stream(input.split(" "))
                .mapToInt(Integer::parseInt)
                .toArray();
        int firstIndex = indices[0];
        int secondIndex = indices[1];

        if (firstIndex == secondIndex || !isIndexValid(elements, firstIndex) || !isIndexValid(elements, secondIndex) ) {
            IO.println("Invalid input! Adding additional elements to the board");
            elements = cheatAction(elements, movesCounter);
        } else {
            if (elements[firstIndex].equals(elements[secondIndex])) {
                String found = elements[firstIndex];
                elements = removedElements(elements, firstIndex, secondIndex);
                IO.println("Congrats! You have found matching elements - %s!".formatted(found));

                if (elements.length == 0) {
                    IO.println("You have won in %d turns!".formatted(movesCounter));
                    return;
                }
            } else {
                IO.println("Try again!");
            }
        }

        input = IO.readln();
    }

    IO.println("Sorry you lose :(");
    IO.println(String.join(" ", elements));
}

private String[] removedElements(String[] elements, int firstIndex, int secondIndex) {
    String[] newElements = new String[elements.length - 2];

    for (int i = 0, offset = 0; i < elements.length; i++) {
        if (i == firstIndex || i == secondIndex) {
            offset++;
            continue;
        }

        newElements[i - offset] = elements[i];
    }

    return newElements;
}

private String[] cheatAction(String[] elements, int movesCounter) {
//    "-{number of moves until now}a"
    String newElement = "-%da".formatted(movesCounter);
    int midIndex = elements.length / 2;
    String[] newElements = new String[elements.length + 2];

    for (int i = 0; i < elements.length; i++) {
        if (i < midIndex) {
            newElements[i] = elements[i];
        } else if (i == midIndex) {
            newElements[i] = newElement;
            newElements[i + 1] = newElement;
            newElements[i + 2] = elements[i];
        } else {
            newElements[i + 2] = elements[i];
        }
    }

    return newElements;
}

private boolean isIndexValid(String[] elements, int index) {
    return 0 <= index && index < elements.length;
}