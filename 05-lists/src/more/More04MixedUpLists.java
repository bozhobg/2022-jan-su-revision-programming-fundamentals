void main() {
    List<Integer> list1 = Arrays.stream(IO.readln().split("\\s+"))
            .map(Integer::valueOf)
            .collect(Collectors.toList());
    List<Integer> list2 = Arrays.stream(IO.readln().split("\\s+"))
            .map(Integer::valueOf)
            .collect(Collectors.toList());

    List<Integer> mixed = new ArrayList<>();
    int[] sizesSorted = getSizesSorted(list1, list2);

    for (int i = 0; i < sizesSorted[0]; i++) {
        mixed.add(list1.get(i));
        mixed.add(list2.get(list2.size() - 1 - i));
    }

    int[] range = getRange(list1, list2, sizesSorted);
    range = Arrays.stream(range).sorted().toArray();
    List<Integer> filteredMixed = new ArrayList<>();

    for (Integer n : mixed) if (range[0] < n && n < range[1]) filteredMixed.add(n);

    Collections.sort(filteredMixed);

    IO.println(filteredMixed.stream()
            .map(String::valueOf)
            .collect(Collectors.joining(" ")));
}

private int[] getRange(List<Integer> list1, List<Integer> list2, int[] sizesSorted) {
    int[] range = new int[2];

    sizesSorted = getSizesSorted(list1, list2);

    if (list1.size() > list2.size()) {
        range[0] = list1.get(sizesSorted[1] - 1);
        range[1] = list1.get(sizesSorted[1] - 2);
    } else {
        range[0] = list2.get(0);
        range[1] = list2.get(1);
    }

    return range;
}

private int[] getSizesSorted(List<Integer> list1, List<Integer> list2) {
    int[] sizesSorted = new int[2];

    if (list1.size() < list2.size()) {
        sizesSorted[0] = list1.size();
        sizesSorted[1] = list2.size();
    } else {
        sizesSorted[0] = list2.size();
        sizesSorted[1] = list1.size();
    }
    return sizesSorted;
}