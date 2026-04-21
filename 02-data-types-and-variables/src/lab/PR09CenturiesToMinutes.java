void main() {
    int centuries = Integer.parseInt(IO.readln());
    int years = centuries * 100;
    double days = years * 365.2422;
    double hours = days * 24;
    double minutes = hours * 60;

    IO.println(
            String.format(
                    "%d centuries = %d years = %.0f days = %.0f hours = %.0f minutes",
                    centuries, years, days, hours, minutes
            )
    );
}