void main() {
    List<Integer> ints = Arrays.stream(IO.readln().split(" "))
            .map(Integer::parseInt)
            .collect(Collectors.toList());
    String input = IO.readln();

    while (!"End".equals(input)) {
        String[] commands = input.split(" ");

        switch (commands[0]) {
            case "Add":
                ints.add(Integer.valueOf(commands[1]));
                break;

            case "Insert": // {number} {index}
                int insertIndex = Integer.parseInt(commands[2]);

                if (isIndexNotValidAndPrint(ints, insertIndex)) {
                    input = IO.readln();
                    continue;
                }

                ints.add(insertIndex, Integer.valueOf(commands[1]));
                break;

            case "Remove":
                int removeIndex = Integer.parseInt(commands[1]);

                if (isIndexNotValidAndPrint(ints, removeIndex)) {
                    input = IO.readln();
                    continue;
                }

                ints.remove(removeIndex);
                break;

            case "Shift":
                int count = Integer.parseInt(commands[2]);

                switch (commands[1]) {
                    case "left":
                        for (int i = 0; i < count; i++) {
                            Integer first = ints.removeFirst();
                            ints.add(first);
                        }
                        break;

                    case "right":
                        for (int i = 0; i < count; i++) {
                            Integer last = ints.removeLast();
                            ints.addFirst(last);
                        }
                        break;
                }

                break;
        }

        input = IO.readln();
    }

    IO.print(ints.stream()
            .map(String::valueOf)
            .collect(Collectors.joining(" ")) );
}

private boolean isIndexNotValidAndPrint(List<Integer> ints, int index) {
    boolean isNotValid = index < 0 || ints.size() <= index;
    if (isNotValid) IO.println("Invalid Index");
    return isNotValid;
}