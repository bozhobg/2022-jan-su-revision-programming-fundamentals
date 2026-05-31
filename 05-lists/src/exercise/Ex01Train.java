void main() {
    List<Integer> wagons = Arrays.stream(IO.readln().split(" "))
            .map(Integer::parseInt)
            .collect(Collectors.toList());
    int maxWagonCapacity = Integer.parseInt(IO.readln());
    String input = IO.readln();

    while (!"end".equals(input)) {
        String[] command = input.split(" ");

        switch (command[0]) {
            case "Add":
                wagons.add(Integer.parseInt(command[1]));
                break;

            default:
                Integer passengers = Integer.parseInt(command[0]);
                for (int i = 0; i < wagons.size(); i++) {
                    int passengersAdded = wagons.get(i) + passengers;
                    if (passengersAdded <= maxWagonCapacity) {
                        wagons.set(i, passengersAdded );
                        break;
                    }
                }
                break;
        }

        input = IO.readln();
    }

    IO.println(wagons.stream()
            .map(String::valueOf)
            .collect(Collectors.joining(" ")));
}