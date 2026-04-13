void main() {
    IO.print("Please select first odd numbers count: ");
    String input = IO.readln();
    int oddsCount = Integer.parseInt(input);

    personalApproach(oddsCount);
    IO.println("======");
    presentationApproach(oddsCount);
}

private void presentationApproach(int oddsCount) {
    int sum = 0;

    for (int i = 1; i <= oddsCount; i++) { // int i = 0; i < oddsCount ... i * 2 + 1
        int currentOddValue = i * 2 - 1;
        sum += currentOddValue;
        IO.println(currentOddValue);
    }

    sumPrinter(sum);
}

void personalApproach(int oddsCount) {
    int currentOddNumber = 1;
    int currentOddNumbersSum = 0;

    for (int i = 0; i < oddsCount; i++) {
        IO.println(currentOddNumber);
        currentOddNumbersSum += currentOddNumber;
        currentOddNumber += 2;
    }

    sumPrinter(currentOddNumbersSum);
}

private static void sumPrinter(int sumValue) {
    IO.println(String.format("Sum: %d", sumValue));
}