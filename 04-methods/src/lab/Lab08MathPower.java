void main() {
    double number = Double.parseDouble(IO.readln());
    int power = Integer.parseInt(IO.readln());

    DecimalFormat decimalFormatter = new DecimalFormat("0.####");

    IO.println(decimalFormatter.format(getPower(number, power)));
}

private BigDecimal getPower(double number, double power) {
    BigDecimal result = new BigDecimal(1);
    BigDecimal base = new BigDecimal(number);

    for (int p = 0; p < power; p++) {
        result = result.multiply(base);
    }

    return result;
}