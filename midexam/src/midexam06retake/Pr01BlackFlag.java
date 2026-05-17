void main() {
    int days = Integer.parseInt(IO.readln());
    int perDay = Integer.parseInt(IO.readln());
    int expected = Integer.parseInt(IO.readln());
    double plunder = 0d;

    for (int d = 1; d <= days; d++) {
        plunder += perDay;

        if (d % 3 == 0) plunder += 0.5 * perDay;
        if (d % 5 == 0) plunder *= 0.7;
    }

    if (expected <= plunder) IO.println("Ahoy! %.2f plunder gained.".formatted(plunder));
//    String.format() -> %% escapes %
    else IO.println("Collected only %.2f%% of the plunder.".formatted(plunder / expected * 100));
}