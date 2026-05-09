void main() {
    int number = Integer.parseInt(IO.readln());

    IO.println(getMultipleOfEvenSumAndOddSum(number));
}

private int getMultipleOfEvenSumAndOddSum(int number) {
    int absolute = number;

    if (number < 0) absolute = (-1) * number;

    return getOddSum(absolute) * getEvenSum(absolute);
}

private int getEvenSum(int number) {
    int temp = number;
    int sum = 0;

    while (temp > 0) {
        int decimal = temp % 10;

        if (decimal % 2 == 0) {
            sum += decimal;
        }

        temp /= 10;
    }

    return sum;
}

private int getOddSum(int number) {
    int temp = number;
    int sum = 0;

    while (temp > 0) {
        int decimal = temp % 10;

        if (decimal % 2 != 0) {
            sum += decimal;
        }

        temp /= 10;
    }

    return sum;
}