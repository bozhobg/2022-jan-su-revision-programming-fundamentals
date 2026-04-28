package more;

import java.util.Scanner;

public class Pr01DataTypeFinder {

    public static void main(String[] args) {
        //  Integer
        //  Floating point
        //  Characters
        //  Boolean
        //  Strings
        //  minus sign '-' is considered negative number (float/integer)

        // [char][ASCI codes]
        // [.] [46]
        // [-] [45]
        // [0-9] [48-57]
        // everything else

        final String FORMATTER = "%s is %s type\n";
        final Scanner SCANNER = new Scanner(System.in);
        String input = SCANNER.nextLine();

        while (!"END".equals(input)) {
            String type = "string";

            if (input.length() == 1) {
                char c = input.charAt(0);
                boolean isDigit = 48 <= c && c <= 57;

                if (isDigit) {
                    type = "integer";
                } else {
                    type = "character";
                }
            } else if ("true".equalsIgnoreCase(input) || "false".equalsIgnoreCase(input)) {
                // strangest border case for (ignore case)
                // others could include: 2., 2.00 (to be considered integer), etc.
                type = "boolean";
            } else {

                int stringLength = input.length();
                boolean isFloatingPointNumber = false;

                for (int i = 0; i < stringLength; i++) {
                    char c = input.charAt(i);

                    if ((c == '-' || c == '+') && i == 0) { // is negative or positive
                        continue;
                    }

                    boolean isDigit = '0' <= c && c <= '9';
                    boolean isPoint = c == '.';
//                    boolean isFloatPoint = i < stringLength - 1;

                    if (isDigit || isPoint) {
                        if (isDigit && !isFloatingPointNumber) {
                            type = "integer";
                        }

                        if (isPoint) {
                            if (//isFloatPoint &&
                                    !isFloatingPointNumber
                            ) {
                                isFloatingPointNumber = true;
                                type = "floating point";
                            } else {
                                type = "string";
                                break;
                            }
                        }
                    } else {
                        type = "string";
                        break;
                    }
                }
            }

            System.out.printf(FORMATTER, input, type);

            input = SCANNER.nextLine();
        }
    }
}