void main() {
    double balance = Double.parseDouble(IO.readln());
    double total = 0;

    String input = IO.readln();

    while (!"Game Time".equals(input)) {
        double price;

        switch (input) {
            case "OutFall 4", "RoverWatch Origins Edition" -> price = 39.99;
            case "CS: OG" -> price = 15.99;
            case "Zplinter Zell" -> price = 19.99;
            case "Honored 2" -> price = 59.99;
            case "RoverWatch" -> price = 29.99;
            default -> {
                IO.println("Not Found");
                input = IO.readln();
                continue;
            }
        }

        if (balance < price) {
            IO.println("Too Expensive");
        } else {
            IO.println("Bought " + input);
            balance -= price;
            total += price;
        }

        if (balance == 0) {
            IO.println("Out of money!");
            return;
        }

        input = IO.readln();
    }

    IO.println(String.format(
            """
            Total spent: $%.2f. Remaining: $%.2f"
            """, total, balance));
}
