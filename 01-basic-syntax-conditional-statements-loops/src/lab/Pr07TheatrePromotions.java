void main() {
    String dayInput = IO.readln("Enter day: ");
    int age = Integer.parseInt(IO.readln("Enter age: "));
    double price = 0;

    if (0 <= age && age <= 18) {
//                enhanced switch needs to cover all cases!
        price = switch (dayInput) {
            case "Weekday" -> 12;
            case "Weekend" -> 15;
            case "Holiday" -> 5;
            default -> 0;
        };
    } else if (18 < age && age <= 64) {
        switch (dayInput) {
            case "Weekday":
                price = 18;
                break;
            case "Weekend":
                price = 20;
                break;
            case "Holiday":
                price = 12;
                break;
        }
    } else if (64 < age && age <= 122) {
        //                enhanced switch needs to cover all cases!
        price = switch (dayInput) {
            case "Weekday" -> 12;
            case "Weekend" -> 15;
            case "Holiday" -> 10;
            default -> 0;
        };
    } else {
        IO.println("Error!");
        return;
    }

    System.out.printf("%.0f$%n", price);
}