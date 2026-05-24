void main() {
    String input = IO.readln();
    double total = 0d;
    double discount = 1d;

    while (!"regular".equals(input) && !"special".equals(input)) {
        double price = Double.parseDouble(input);
        if (price <= 0) IO.println("Invalid price!");
        total += price;

        input = IO.readln();
    }

    if (total == 0) {
        IO.println("Invalid order!");
        return;
    }

    if ("special".equals(input)) discount = 0.9;

    IO.println("""
            Congratulations you've just bought a new computer!
            Price without taxes: %.2f$
            Taxes: %.2f$
            -----------
            Total price: %.2f$"""
            .formatted(total, total * 0.2, total * discount * 1.2));
}