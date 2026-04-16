void main() {
//    ((daysInMonth * capsulesCount) * pricePerCapsule)
    final Scanner SCANNER = new Scanner(System.in);
    int ordersCount = Integer.parseInt(SCANNER.nextLine());

    double total = 0;

    for (int i = 0; i < ordersCount; i++) {
        double pricePerCapsule = Double.parseDouble(SCANNER.nextLine());
        int days = Integer.parseInt(SCANNER.nextLine());
        int capsulesCount = Integer.parseInt(SCANNER.nextLine());

        double orderTotal = pricePerCapsule * days * capsulesCount;
        System.out.printf("The price of the coffee is: $%.2f\n", orderTotal);

        total += orderTotal;
    }

    System.out.printf("Total: $%.2f\n", total);
}