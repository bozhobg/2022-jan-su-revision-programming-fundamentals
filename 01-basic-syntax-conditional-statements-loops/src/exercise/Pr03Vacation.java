void main() {
    int groupSize = Integer.parseInt(IO.readln());
    String groupType = IO.readln();
    String dayInput = IO.readln();

    double regularPrice;
    double totalPrice = 0;
//    use of 3rd variable discount

    switch (groupType) {
        case "Students" -> {
            regularPrice = switch (dayInput) {
                case "Friday" -> 8.45;
                case "Saturday" -> 9.80;
                case "Sunday" -> 10.46;
                default -> 0;
            };

            totalPrice = groupSize * regularPrice;

            if (groupSize >= 30) {
                totalPrice *= 0.85;
            }
        }
        case "Business" -> {
            regularPrice = switch (dayInput) {
                case "Friday" -> 10.90;
                case "Saturday" -> 15.60;
                case "Sunday" -> 16;
                default -> 0;
            };

            if (groupSize >= 100) {
                groupSize -= 10;
            }

            totalPrice = regularPrice * groupSize;
        }
        case "Regular" -> {
            regularPrice = switch (dayInput) {
                case "Friday" -> 15;
                case "Saturday" -> 20;
                case "Sunday" -> 22.50;
                default -> 0;
            };

            totalPrice = groupSize * regularPrice;

            if (groupSize >= 10 && groupSize <= 20) {
                totalPrice *= 0.95;
            }
        }
    }

    System.out.printf("Total regularPrice: %.2f", totalPrice);
}