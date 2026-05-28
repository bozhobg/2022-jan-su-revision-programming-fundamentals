void main() {
    List<Integer> numbers = Arrays.stream(IO.readln().split(" "))
            .map(Integer::parseInt)
            .collect(Collectors.toList());
    int size = numbers.size() / 2;

    for (int i = 0; i < size; i++) {
        numbers.set(i, numbers.get(i) + numbers.get(numbers.size() - 1));
        numbers.remove(numbers.size() - 1);
    }

    IO.println(numbers.stream()
            .map(String::valueOf)
            .collect(Collectors.joining(" ")));
}