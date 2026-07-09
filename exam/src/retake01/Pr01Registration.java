package retake01;

class Pr01Registration {

    void main() {
        StringBuilder username = new StringBuilder(IO.readln());
        String input = IO.readln();

        while (!"Registration".equals(input)) {
            String[] split = input.split("\\s");
            String command = split[0];

            switch (command) {
                case "Letters":
//                    "Letters {Lower/Upper}"
                    StringBuilder toCase = getInCase(username, split[1]);
                    if (toCase != null) {
                        username = toCase;
                        IO.println(username);
                    }
                    break;
                case "Reverse":
//                    "Reverse {startIndex} {endIndex}"
                    printReversedSubstring(username, Integer.parseInt(split[1]), Integer.parseInt(split[2]));
                    break;
                case "Substring":
//                    "Substring {substring}"
                    cutSubstringAndPrint(username, split[1]);
                    break;
                case "Replace":
//                    "Replace {char}"
                    username = replaceChar(username, split[1]);
                    IO.println(username);
                    break;
                case "IsValid":
//                    "IsValid {char}"
                    IO.println(isValidWithChar(username, split[1])
                            ? "Valid username."
                            : "%s must be contained in your username.".formatted(split[1]));
                    break;
            }

            input = IO.readln();
        }
    }

    private boolean isValidWithChar(StringBuilder username, String charAsString) {

        return username.indexOf(charAsString) != -1;
    }

    private StringBuilder replaceChar(StringBuilder username, String charAsString) {
        return new StringBuilder(username.toString().replaceAll(charAsString, "-"));
    }

    private void cutSubstringAndPrint(StringBuilder username, String substring) {
        int index = username.indexOf(substring);

        if (index == -1) {
            IO.println("The username %s doesn't contain %s.".formatted(username, substring));
            return;
        }

        do {
            username.delete(index, index + substring.length());
            index = username.indexOf(substring);
        } while (index != -1);

        IO.println(username);
    }

    private void printReversedSubstring(StringBuilder username, int startIndex, int endIndex) {
        if (startIndex < 0 || endIndex >= username.length()) return;
        IO.println(new StringBuilder(username.substring(startIndex, endIndex + 1)).reverse());
    }

    private StringBuilder getInCase(StringBuilder username, String lettersCase) {
        return switch (lettersCase) {
            case "Upper" -> new StringBuilder(username.toString().toUpperCase());
            case "Lower" -> new StringBuilder(username.toString().toLowerCase());
            default -> null;
        };
    }
}
