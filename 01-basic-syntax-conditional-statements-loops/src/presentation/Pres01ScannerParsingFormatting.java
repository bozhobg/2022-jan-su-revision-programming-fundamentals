import java.util.Scanner;

private static String INTEGER_FORMATTER = """
        Data Type: %s
        Value: %03d
        """;
private static String DOUBLE_FORMATER = """
        Data Type: %s
        Value: %.3f
        """;

private Scanner SC = new Scanner(System.in);

void main() {
    String input = SC.nextLine();
    parseInputAndPrintInteger(input);
//    parseInputAndPrintDouble(input);
}

void parseInputAndPrintInteger(String input) {
    int parse = Integer.parseInt(input);
    System.out.printf(INTEGER_FORMATTER, ((Object) parse).getClass().getSimpleName(), parse);
}

void parseInputAndPrintDouble(String input) {
    double parsed = Double.parseDouble(input);
    System.out.printf(DOUBLE_FORMATER, ((Object) parsed).getClass().getSimpleName(), parsed);
}


