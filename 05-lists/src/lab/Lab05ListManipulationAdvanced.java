void main() {
    List<Integer> numbers = Arrays.stream(IO.readln().split(" "))
            .map(Integer::parseInt)
            .collect(Collectors.toList());
    String input = IO.readln();

    while (!"end".equals(input)) {
        String[] command = input.split(" ");

        switch (command[0]) {
            case "Contains":
                boolean isContained = numbers.contains(Integer.valueOf(command[1]));
                IO.println(isContained ? "Yes" : "No such number");
                break;
            case "Print":
                if ("odd".equals(command[1])) {
                    IO.println(getByRemainderOfDivisionByTwo(numbers, 0).stream()
                            .map(String::valueOf)
                            .collect(Collectors.joining(" ")));
                }

                if ("odd".equals(command[1])) {
                    IO.println(getByRemainderOfDivisionByTwo(numbers, 1).stream()
                            .map(String::valueOf)
                            .collect(Collectors.joining(" ")));
                }

                break;
            case "Get":
                if ("sum".equals(command[1])) IO.println(getSum(numbers));
                break;
            case "Filter":
                IO.println(
                        getByCondition(numbers, command[1], Integer.parseInt(command[2]))
                                .toString()
                                .replaceAll("[\\[\\],]?", "")
                );
        }

        input = IO.readln();
    }

//    IO.println(numbers.stream()
//            .map(String::valueOf)
//            .collect(Collectors.joining(" ")));
}

private List<Integer> getByCondition(List<Integer> numbers, String condition, int num) {
    List<Integer> result = new ArrayList<>();

    switch (condition) {
        case "<":
            for (Integer n : numbers) if (n < num) result.add(n);
            break;
        case ">":
            for (Integer n : numbers) if (n > num) result.add(n);
            break;
        case "<=":
            for (Integer n : numbers) if (n <= num) result.add(n);
            break;
        case ">=":
            for (Integer n : numbers) if (n >= num) result.add(n);
            break;
    }

    return result;
}

private Integer getSum(List<Integer> numbers) {
    int sum = 0;
    for (Integer n : numbers) sum += n;
    return sum;
}

private List<Integer> getByRemainderOfDivisionByTwo(List<Integer> numbers, int remainder) {
    List<Integer> result = new ArrayList<>();

    for (Integer n : numbers) {
        if (n % 2 == remainder) result.add(n);
    }

    return result;
}
