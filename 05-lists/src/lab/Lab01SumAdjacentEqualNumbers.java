void main() {
    List<Double> numbers = Arrays.stream(IO.readln().split(" "))
            .map(Double::parseDouble)
            .collect(Collectors.toList());

    for (int i = 0; i < numbers.size() - 1; i++) {
        if (numbers.get(i).equals(numbers.get(i + 1))) {
            numbers.set(i + 1, numbers.get(i) + numbers.get(i + 1));
            numbers.remove(i);
            i = -1;
        }
    }

    IO.println(joinElementsByDelimiter(numbers, " "));
}

private String joinElementsByDelimiter(List<Double> list, String delimiter) {
    String output = "";

    for (Double d : list) {
        output += new DecimalFormat("0.#").format(d) + delimiter;
    }

    return output;
}