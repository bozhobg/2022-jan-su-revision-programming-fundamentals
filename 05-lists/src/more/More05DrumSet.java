void main() {
    double savings = Double.parseDouble(IO.readln());
   List<Integer> drumSetInitialState = Arrays.stream(IO.readln().split("\\s+"))
            .map(Integer::valueOf)
            .collect(Collectors.toList());
    List<Integer> drumSet = new ArrayList<>();
    drumSet.addAll(drumSetInitialState);

    String input = IO.readln();

    while (!"Hit it again, Gabsy!".equals(input)) {
        int hitPower = Integer.parseInt(input);

        for (int i = 0; i < drumSet.size(); i++) {
            Integer drumQuality = drumSet.get(i);

            if (drumQuality <= hitPower) {
                double price = 3 * drumSetInitialState.get(i);

                if (price <= savings) {
                    savings -= price;
                    drumSet.set(i, drumSetInitialState.get(i));
                } else {
                    drumSet.remove(i);
                    drumSetInitialState.remove(i);
                    i--;

                    if (drumSet.isEmpty()) break;
                }

            } else {
                drumSet.set(i, drumQuality - hitPower);
            }
        }

        input = IO.readln();
    }

    IO.println(drumSet.stream()
            .map(String::valueOf)
            .collect(Collectors.joining(" ")));
    IO.println("Gabsy has %.2flv.".formatted(savings));

}