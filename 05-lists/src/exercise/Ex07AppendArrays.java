void main() {
    String[] rawArraysData = IO.readln().split("\\|");
    List<List<Integer>> arrays = new ArrayList<>();

    for (String rawData : rawArraysData) {
        if (rawData.trim().isEmpty()) continue;

        List<Integer> array = Arrays.stream(rawData.trim().split("\\s+"))
                .map(Integer::parseInt)
                .collect(Collectors.toList());

        arrays.add(array);
        // arrays.addFirst(array);
    }

    Collections.reverse(arrays);
    String result = "";

    for (List<Integer> array : arrays) {
        result += array.toString().replaceAll("[\\[\\],]", "") + " ";
    }

    IO.println(result.trim());
}