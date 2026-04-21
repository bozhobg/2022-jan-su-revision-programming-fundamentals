void main() {
    int n = Integer.parseInt(IO.readln());
    BigDecimal sum = new BigDecimal(0);
    for (int i = 0; i < n; i++) {
        sum = sum.add(new BigDecimal(IO.readln()));
    }
    IO.println(sum);
}