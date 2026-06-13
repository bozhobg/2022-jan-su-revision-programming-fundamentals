void main() {
    IO.println(getFactorial(Long.parseLong(IO.readln())));
}

private BigInteger getFactorial(long n) {
    if (n == 1) return new BigInteger("1");

    return new BigInteger(String.valueOf(n)).multiply(getFactorial(n - 1));
}