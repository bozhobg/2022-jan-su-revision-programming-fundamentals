package exercise;

class Ex05MultiplyByBigNumber {

    void main() {
        StringBuilder bigNum = new StringBuilder(IO.readln());
        int multiplier = Integer.parseInt(IO.readln());
        int decimalSurplus = 0;

        for (int d = bigNum.length() - 1; d >= 0; d--) {
            int digit = Integer.parseInt(bigNum.substring(d, d + 1));

            int result = digit * multiplier + decimalSurplus;

            decimalSurplus = result / 10;
            result %= 10;

            bigNum.setCharAt(d, (char) (48 + result));

            if (d == 0 && decimalSurplus != 0) bigNum.insert(0, decimalSurplus);
        }

        IO.println(bigNum);
    }
}
