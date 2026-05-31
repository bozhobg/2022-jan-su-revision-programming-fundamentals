void main() {
    List<Integer> integers = Arrays.stream(IO.readln().split(" "))
            .map(Integer::parseInt)
            .collect(Collectors.toList());
    String input = IO.readln();

    while (!"end".equals(input)) {
        String[] command = input.split(" ");

        switch (command[0]) {
            case "Delete":
//                Delete {element}
                integers.removeIf(e -> e.equals(Integer.parseInt(command[1])));
                break;

            case "Insert":
//                Insert {element} {position}
                Integer e = Integer.valueOf(command[1]);
                int p = Integer.parseInt(command[2]);
                integers.add(p, e);
                break;
        }

        input = IO.readln();
    }

    IO.println(integers.stream()
            .map(String::valueOf)
            .collect(Collectors.joining(" ")));
}