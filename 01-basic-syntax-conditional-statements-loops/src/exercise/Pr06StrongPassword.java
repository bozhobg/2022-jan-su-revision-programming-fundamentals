void main() {
    /*
    145
    145 % 10 = 5
    145 / 10 = 14
    14 % 10 = 4
    14 / 10 = 1
    1 % 10 = 1
    0 / 10 = 0 -> no more numbers
     */

    int number, workNumber;
    number = workNumber = Integer.parseInt(IO.readln());

    int factorialsSum = 0;
    int remainder = workNumber % 10;

    while (workNumber != 0) {
        int currentFactorial = 1;

        for (int i = 1; i <= remainder; i++) {
            currentFactorial *= i;
        }

        factorialsSum += currentFactorial;

        workNumber /= 10;
        remainder = workNumber % 10;
    }

    String result = factorialsSum == number ? "yes" :"no";
    IO.println(result);
}