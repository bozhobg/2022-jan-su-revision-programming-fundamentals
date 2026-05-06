void main() {
    double width = Double.parseDouble(IO.readln());
    double length = Double.parseDouble(IO.readln());
    IO.println(calculateRectArea(width, length));
}

private double calculateRectArea(double width, double length) {
    return width * length;
}