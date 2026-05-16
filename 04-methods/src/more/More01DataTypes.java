void main() {
//    int, double, or string

    String dataType = IO.readln();
    String data = IO.readln();

    String result = switch (dataType) {
        case "int" -> getResult(Integer.parseInt(data));
        case "real" -> getResult(Double.parseDouble(data));
        case "string" -> getResult(data);
        default -> "";
    };

    IO.println(result);
}

private String getResult(int n) {
    return n * 2 + "";
}

private String getResult(double d) {
    return String.format("%.2f", d * 1.5);
}

private String getResult(String s) {
    return String.format("$%s$", s);
}

