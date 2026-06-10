void main() {
    List<Character> chars = new ArrayList<>();
    List<Integer> take = new ArrayList<>();
    List<Integer> skip = new ArrayList<>();

    for (char c : IO.readln().toCharArray()) {
        if (48 <= c && c <= 57) {
//            always even count
            if (take.size() == skip.size()) take.add((int) c - 48);
            else skip.add((int) c - 48);
        } else {
            chars.add(c);
        }
    }

    int equalSize = take.size();
    int nextIndex = 0;

    for (int i = 0; i < equalSize; i++) {
        int nextTake = take.get(i);
        nextIndex += nextTake;
        int skipOffset = skip.get(i);

        if (chars.size() <= nextIndex || chars.size() <= nextIndex + skipOffset) break;
        chars.subList(nextIndex, nextIndex + skipOffset).clear();
    }

    IO.println(chars.stream()
            .map(String::valueOf)
            .collect(Collectors.joining("")));
}