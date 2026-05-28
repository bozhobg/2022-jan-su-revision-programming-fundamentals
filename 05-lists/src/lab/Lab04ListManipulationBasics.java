void main() {
    List<Integer> numbers = Arrays.stream(IO.readln().split(" "))
            .map(Integer::parseInt)
            .collect(Collectors.toList());
    String input = IO.readln();

    while (!"end".equals(input)) {
        String[] command = input.split(" ");

        switch (command[0]) {
            case "Add":
                numbers.add(Integer.valueOf(command[1]));
                break;
            case "Remove":
                numbers.remove(Integer.valueOf(command[1]));
                break;
            case "RemoveAt":
                numbers.remove(Integer.parseInt(command[1]));
                break;
            case "Insert":
                numbers.add(Integer.parseInt(command[2]), Integer.valueOf(command[1]));
                break;
        }

        input = IO.readln();
    }

    IO.println(numbers.stream()
            .map(String::valueOf)
            .collect(Collectors.joining(" ")));
}