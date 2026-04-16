void main() {
//    lightsabers (10% more rounded up), belts (6th is free), and robes
//    given the amount of money
//    give number of students
//    given price for each item

    final Scanner SCANNER = new Scanner(System.in);
    double moneyAmount = Double.parseDouble(SCANNER.nextLine());
    int studentsCount = Integer.parseInt(SCANNER.nextLine());
    double lightsaberPrice = Double.parseDouble(SCANNER.nextLine());
    double robePrice = Double.parseDouble(SCANNER.nextLine());
    double beltPrice = Double.parseDouble(SCANNER.nextLine());

    /*
    Rounding up arithmetically with integer division
     2 * 1.1 = 2.2
     2 * 11 / 10 = 2 + 1
     */
    
    double sumNeeded = ((studentsCount * 11 / 10 + 1) * lightsaberPrice) + // TODO: lightsaber count rounded up to next integer
            ((studentsCount - (studentsCount / 6)) * beltPrice) +
            studentsCount * robePrice;

    String result = sumNeeded <= moneyAmount
            ? String.format("The money is enough - it would cost %.2flv.", sumNeeded)
            : String.format("George Lucas will need %.2flv more.", sumNeeded - moneyAmount);

    System.out.println(result);
}

