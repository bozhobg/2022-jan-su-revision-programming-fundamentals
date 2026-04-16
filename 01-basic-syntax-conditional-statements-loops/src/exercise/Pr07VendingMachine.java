void main() {
//    coins 0.1, 0.2, 0.5, 1, 2
//    "Nuts" 2.0, "Water" 0.7, "Crisps" 1.5, "Soda" 0.8, "Coke" 1

    final Scanner SCANNER = new Scanner(System.in);
    String input = SCANNER.nextLine();
    double coinsSum = 0;

    while (!input.equals("Start")) {
        double coin = Double.parseDouble(input);

        switch (coin) {
            case 0.1, 0.2, 0.5, 1d, 2d -> coinsSum += coin;
            default -> System.out.printf("Cannot accept %.2f\n", coin);
        }

        input = SCANNER.nextLine();
    }

    input = SCANNER.nextLine();

    while (!input.equals("End")) {

        double productPrice = 0d;
        String result = "";
        // flag in order to avoid default 0d productPrice check and take into account invalid input
        boolean isValidProduct = true;

        switch (input) {
            case "Nuts":
                productPrice = 2.0;
                break;
            case "Water":
                productPrice = 0.7;
                break;
            case "Crisps":
                productPrice = 1.5;
                break;
            case "Soda":
                productPrice = 0.8;
                break;
            case "Coke":
                productPrice = 1d;
                break;
            default:
                result = "Invalid product";
                isValidProduct = false;
                break;
        }

        // w/out flag check will continue to assign values to result for products with default 0 price

        if (!isValidProduct) {
//            empty body just for the sake of it, and verbose && isValidProduct checks
        } else if (coinsSum >= productPrice
//                && isValidProduct
        ) {
            result = String.format("Purchased %s", input);
            coinsSum -= productPrice;
        } else if (coinsSum < productPrice
//                && isValidProduct
        ) {
            result = "Sorry, not enough money";
        }

        IO.println(result);

        input = SCANNER.nextLine();
    }

    System.out.printf("Change: %.2f", coinsSum);
}