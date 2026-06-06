void main() {
    //  merge {startIndex} {endIndex}
    //  divide {index} {partitions}

//    Arrays.asList(...) and stream().toList() -> return Unmodifiable collections!!!
    List<String> data = Arrays.stream(IO.readln().split("\\s+"))
            .collect(Collectors.toList());
    String input = IO.readln();

    while (!"3:1".equals(input)) {
        String[] command = input.split("\\s");
        int param1 = Integer.parseInt(command[1]);
        int param2 = Integer.parseInt(command[2]);

        switch (command[0]) {
            case "merge":
                merge(data, param1, param2);
                break;
            case "divide":
                divide(data, param1, param2);
                break;
        }

        input = IO.readln();
    }

    String result = String.join(" ", data);
    IO.println(result);
}

private void merge(List<String> data, int givenStartIndex, int givenEndIndex) {
    int[] indicesInRange = getIndicesRange(data, givenStartIndex, givenEndIndex);
    if (indicesInRange[0] == -1 || indicesInRange[1] == -1) return;
    List<String> subList = data.subList(indicesInRange[0], indicesInRange[1] + 1);
    String merged = String.join("", subList);
    subList.clear();

//    TODO: simultaneous concat and remove -> saving computation (skipped in favour of next comment)
//    DONE: inner workings of SubList with research and need for
//          nested static/non-static, inner/outer, abstract and shadowing classes

    data.add(indicesInRange[0], merged);
}

private int[] getIndicesRange(List<String> data, int givenStartIndex, int givenEndIndex) {
    int[] range = {-1, -1};

    if ((givenStartIndex < 0 && givenEndIndex < 0) || (data.size() <= givenStartIndex && data.size() <= givenEndIndex)) return range;

    int min = Math.min(givenStartIndex, givenEndIndex);
    int max = Math.max(givenStartIndex, givenEndIndex);

    range[0] = Math.max(min, 0);
    range[1] = Math.min(max, data.size() - 1);

    return range;
}

private void divide(List<String> data, int index, int partitions) {
    if (!isIndexValid(data, index)) return;
    String undivided = data.remove(index);

    List<String> dividedList = new ArrayList<>();
    int dividedLength = undivided.length() / partitions;

    for (int p = 0; p < partitions; p++) {
        int start = p * dividedLength;
        int end = start + dividedLength;
        String partition;

        if (p == partitions - 1) partition = undivided.substring(start);
        else partition = undivided.substring(start, end);

        dividedList.add(partition);
    }

    data.addAll(index, dividedList);
}

private boolean isIndexValid(List<String> data, int index) {
    return 0 <= index && index < data.size();
}
