void main() {
//    TODO: other ways to solve 3 numbers sort
//    TODO: check against judge

    Scanner SCANNER = new Scanner(System.in);
    double least, mid, greatest;

    double number1 = Double.parseDouble(SCANNER.nextLine());
    double number2 = Double.parseDouble(SCANNER.nextLine());

    if (number1 < number2) {
        least = number1;
        greatest = number2;
    } else if (number1 > number2) {
        least = number2;
        greatest = number1;
    } else {
        least = greatest = number1;
    }

    double number3 = Double.parseDouble(SCANNER.nextLine());

    if (number3 > least && number3 < greatest) {
        mid = number3;
    } else if (number3 <= least) {
        mid = least;
        least = number3;
    } else {
        mid = greatest;
        greatest = number3;
    }

    System.out.printf("%.0f\n", greatest);
    System.out.printf("%.0f\n", mid);
    System.out.printf("%.0f\n", least);
}