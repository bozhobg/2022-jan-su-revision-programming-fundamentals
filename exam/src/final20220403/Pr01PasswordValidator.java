package final20220403;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

class Pr01PasswordValidator {

    void main() {
        StringBuilder password = new StringBuilder(IO.readln());
        doCommands(password);
    }

    private void doCommands(StringBuilder password) {
        String input = IO.readln();
        while (!"Complete".equals(input)) {
            String[] split = input.split("\\s");
            String command = split[0];
            switch (command) {
                case "Make":
//                    "Make Upper {index}"
//                    "Make Lower {index}"
                    changeCharCase(split[1], password, Integer.parseInt(split[2]));
                    break;

                case "Insert":
//                    "Insert {index} {char}"
                    insertCharAtIndex(password, Integer.parseInt(split[1]), split[2].charAt(0));
                    break;

                case "Replace":
//                    "Replace {char} {value}"
                    replaceCharWithCalculatedValue(password, split[1], Integer.parseInt(split[2]));
                    break;

                case "Validation":
//                    "Validation"
                    validatePassword(password);
                    break;
            }

            input = IO.readln();
        }
    }

    private void validatePassword(StringBuilder password) {
        validatePasswordLength(password);
        validateLettersDigitsUnderscore(password);
        validateUpperCase(password);
        validateLowerCase(password);
        validateDigit(password);
    }

    private boolean validateDigit(StringBuilder password) {
        String regex = "\\d";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(password);
        boolean result = matcher.find();
        if (!result) IO.println("Password must consist at least one digit!");
        return result;
    }

    private boolean validateLowerCase(StringBuilder password) {
        String regex = "[a-z]";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(password);
        boolean result = matcher.find();
        if (!result) IO.println("Password must consist at least one lowercase letter!");
        return result;
    }

    private boolean validateUpperCase(StringBuilder password) {
        String regex = "[A-Z]";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(password);
        boolean result = matcher.find();
        if (!result) IO.println("Password must consist at least one uppercase letter!");
        return result;
    }

    private boolean validateLettersDigitsUnderscore(StringBuilder password) {
        String regex = "\\w+";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(password);
        boolean result = matcher.find();
        if (!result) IO.println("Password must consist only of letters, digits and _!");
        return result;
    }

    private boolean validatePasswordLength(StringBuilder password) {
        boolean result = password.length() >= 8;
        if (!result) IO.println("Password must be at least 8 characters long!");
        return result;
    }

    private void replaceCharWithCalculatedValue(StringBuilder password, String c, int v) {
        int index = password.indexOf(c);
        if (index == -1) return;

        String calculatedChar = String.valueOf((char) (c.charAt(0) + v));
        while (index != -1) {
            password.replace(index, index + 1, calculatedChar);
            index = password.indexOf(c);
        }
        IO.println(password);
    }

    private void insertCharAtIndex(StringBuilder password, int index, char c) {
        if (index < 0 || password.length() <= index) return;
        password.insert(index, c);
        IO.println(password);
    }

    private void changeCharCase(String caseType, StringBuilder password, int index) {
        char c = password.charAt(index);

        switch (caseType) {
            case "Upper":
                password.replace(index, index + 1, String.valueOf(Character.toUpperCase(c)));
                break;
            case "Lower":
                password.replace(index, index + 1, String.valueOf(Character.toLowerCase(c)));
                break;
        }

        IO.println(password);
    }
}
