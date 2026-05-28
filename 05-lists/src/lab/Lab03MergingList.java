void main() {
    List<Integer> first = Arrays.stream(IO.readln().split(" "))
            .map(Integer::parseInt)
            .collect(Collectors.toList());
    List<Integer> second = Arrays.stream(IO.readln().split(" "))
            .map(Integer::parseInt)
            .collect(Collectors.toList());
    List<Integer> merged = new ArrayList<>();

    for (int i = 0; i < Math.min(first.size(), second.size()); i++) {
         merged.add(first.get(i));
         merged.add(second.get(i));
    }

    if (first.size() > second.size()) merged.addAll(getRemainingElements(first, second));
    if (first.size() < second.size()) merged.addAll(getRemainingElements(second, first));

    IO.println(merged.stream()
            .map(String::valueOf)
            .collect(Collectors.joining(" ")) );
}

private List<Integer> getRemainingElements(List<Integer> longer, List<Integer> shorter) {
    List<Integer> remainingElements = new ArrayList<>();
    int start = shorter.size();
    return longer.subList(start, longer.size());
}