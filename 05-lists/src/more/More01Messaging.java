void main() {
    List<Integer> ints = Arrays.stream(IO.readln().split("\\s+"))
            .map(Integer::valueOf)
            .collect(Collectors.toList());
    List<Character> chars = getCharactersAsList(IO.readln());

    String result = "";

    for (Integer n : ints) result += removeFromChars(getDigitsSum(n), chars);

    IO.println(result);
}

private char removeFromChars(Integer n, List<Character> chars) {
    int size = chars.size();
    int index = n % size;
    return chars.remove(index);
}

private List<Character> getCharactersAsList(String string) {
    List<Character> chars = new ArrayList<>();
    for (char c : string.toCharArray()) chars.add(c);
    return chars;
}

private int getDigitsSum(int n) {
    int sum = 0;

    while (n != 0) {
        sum += n % 10;
        n /= 10;
    }

    return sum;
}