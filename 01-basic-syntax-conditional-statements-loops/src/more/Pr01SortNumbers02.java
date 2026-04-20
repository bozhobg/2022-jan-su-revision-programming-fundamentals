void main() {
//    TODO: check against judge
    final Scanner SCANNER = new Scanner(System.in);

    double first = Double.parseDouble(SCANNER.nextLine());
    double second = Double.parseDouble(SCANNER.nextLine());
    double temp;

    if (first > second) {
        temp = first;
        first = second;
        second = temp;
    }

    double third = Double.parseDouble(SCANNER.nextLine());

    if (third <= first) {
        temp = first;
        first = third;
        third = second;
        second = temp;
    } else if (third < second) {
        temp = second;
        second = third;
        third = temp;
    }

    System.out.printf("%.0f\n", third);
    System.out.printf("%.0f\n", second);
    System.out.printf("%.0f\n", first);
}