void main() {
//    / * + -
    double a = Double.parseDouble(IO.readln());
    String op = IO.readln();
    double b = Double.parseDouble(IO.readln());

    System.out.printf("%.2f", calculate(a, op, b));
}

private double calculate(double a, String op, double b) {
    return switch(op) {
        case "/" -> a / b;
        case "*" -> a * b;
        case "+" -> a + b;
        case "-" -> a - b;
        default -> 0;
    };
}