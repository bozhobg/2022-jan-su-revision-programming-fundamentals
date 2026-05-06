void main() {
    String product = IO.readln();
    int quantity = Integer.parseInt(IO.readln());
    System.out.printf("%.2f", calculateTotal(getProductPrice(product),quantity));
}

double getProductPrice(String product) {
    return switch (product) {
        case "coffee" -> 1.50;
        case "water" -> 1.00;
        case "coke" -> 1.40;
        case "snacks" -> 2.00;
        default -> 0;
    };
}

double calculateTotal(double price, int quantity) {
    return price * quantity;
}
