void main() {
    List<Integer> deck1 = Arrays.stream(IO.readln().split(" "))
            .map(Integer::valueOf)
            .collect(Collectors.toList());
    List<Integer> deck2 = Arrays.stream(IO.readln().split(" "))
            .map(Integer::valueOf)
            .collect(Collectors.toList());

    while (!deck1.isEmpty() && !deck2.isEmpty()) {
        Integer cardDeck1 = deck1.removeFirst();
        Integer cardDeck2 = deck2.removeFirst();
        int card1ComparedToCard2 = cardDeck1.compareTo(cardDeck2);

        if (card1ComparedToCard2 < 0) {
            deck2.add(cardDeck2);
            deck2.add(cardDeck1);
        }

        if (card1ComparedToCard2 > 0) {
            deck1.add(cardDeck1);
            deck1.add(cardDeck2);
        }
    }

    boolean isFirstPlayerWinner = deck2.isEmpty();
    String winner = "";
    Integer sum = 0;

    if (isFirstPlayerWinner) {
        winner = "First";
        sum = getSum(deck1);
    } else {
        winner = "Second";
        sum = getSum(deck2);
    }

    IO.println("%s player wins! Sum: %d.".formatted(winner, sum));
}

private Integer getSum(List<Integer> deck) {
    Integer sum = 0;
    for (Integer n : deck) sum += n;
    return sum;
}