void main() {
//    TODO: check against judge (CASE: workers cannot consume more then total amount?)
    int yield = Integer.parseInt(IO.readln());
    int total = 0;
    int days = 0;

    while (yield >= 100) {
        total += yield;
        total -= 26;
        yield -= 10;
        days++;
    }

    total -= 26;

    IO.println(days);
    IO.println(total);
}