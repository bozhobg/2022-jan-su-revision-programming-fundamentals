void main() {
    List<Integer> pokemons = Arrays.stream(IO.readln().split("\\s+"))
            .map(Integer::parseInt)
            .collect(Collectors.toList());
    int sum = 0;

    while (!pokemons.isEmpty()) {
        int removedValue = getRemovedValue(pokemons, Integer.parseInt(IO.readln()));
        sum += removedValue;
        modifyPokemons(pokemons, removedValue);
    }

    IO.println(sum);
}

private void modifyPokemons(List<Integer> pokemons, Integer value) {
    for (int i = 0; i < pokemons.size(); i++) {
        Integer e = pokemons.get(i);
        if (e <= value) pokemons.set(i, e + value);
        else pokemons.set(i, e - value);
    }
}

private Integer getRemovedValue(List<Integer> pokemons, int index) {
    Integer value;

    if (index < 0) {
        value = pokemons.get(0);
        pokemons.set(0, pokemons.getLast());
    } else if (pokemons.size() <= index) {
        value = pokemons.getLast();
        pokemons.set(pokemons.size() - 1, pokemons.getFirst());
    } else {
        value = pokemons.remove(index);
    }

    return value;
}