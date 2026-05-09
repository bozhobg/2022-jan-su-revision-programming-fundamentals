void main() {
    String inputType = IO.readln();
    String inputA = IO.readln();
    String inputB = IO.readln();

    IO.println(parseAndReturnMax(inputType, inputA, inputB));
}

private String parseAndReturnMax(String inputType, String inputA, String inputB) {
    String result = "";

    switch (inputType) {
        case "int":
            result += getMax(Integer.parseInt(inputA), Integer.parseInt(inputB));
            break;
        case "char":
            result += getMax(inputA.charAt(0), inputB.charAt(0));
            break;
        case "string":
            result += getMax(inputA, inputB);
            break;

    }

    return result;
}

private int getMax(int a, int b) {
    return a >= b ? a : b;
}

private char getMax(char a, char b) {
    return a >= b ? a : b;
}

private String getMax(String a, String b) {
    return a.compareTo(b) >= 0 ? a : b;
}