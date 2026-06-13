void main () {
    List<String> words = Arrays.stream(IO.readln().split("\\s+"))
            .collect(Collectors.toList());
    Random rnd = new Random();

    for (int i = 0; i < words.size();i++) {
        int swapIndex = rnd.nextInt(words.size());
        String tmp = words.get(swapIndex);
        words.set(swapIndex, words.get(i));
        words.set(i, tmp);
    }

    IO.println(String.join("\n", words));
}