void main() {
    int power, remaining;
    power = remaining = Integer.parseInt(IO.readln()); // N
    int distance = Integer.parseInt(IO.readln()); // M
    int exhaustion = Integer.parseInt(IO.readln()); // Y
    int pokes = 0;

//    power - distance until power < distance
//    count when power > distance
//    power == 0.5 * original power exact => power / exh (if possible div between ints, else continue)
//    when distance > power output: remaining power and count

// N - M
    while (remaining >= distance) {
        pokes++;
        remaining -= distance;
        if (power % 2 == 0 && power == remaining * 2) {
            remaining /= exhaustion;
        }
    }

    IO.println(remaining);
    IO.println(pokes);
}

