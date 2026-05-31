void main() {
    List<Integer> numbers = Arrays.stream(IO.readln().split(" "))
            .map(Integer::parseInt)
            .collect(Collectors.toList());

    numbers.removeIf(e -> e < 0);
    Collections.reverse(numbers);

    if (numbers.isEmpty()) IO.println("empty");
    else IO.println(numbers.toString().replaceAll("[\\[\\],]", ""));
}