package more;

class More01ExtractPersonInfo {

    void main() {
        int lines = Integer.parseInt(IO.readln());
        for (int l = 0; l < lines; l++) IO.println(extractData(IO.readln()));
    }

    private String extractData(String input) {
        final String format = "%s is %d years old.";

        boolean isNameExtracted = false;
        boolean inName = false;
        StringBuilder name = new StringBuilder();

        boolean inAge = false;
        boolean isAgeExtracted = false;
        StringBuilder age = new StringBuilder();

        for (char c : input.toCharArray()) {
            if (c == '|' && !isNameExtracted && inName) {
                inName = false;
                if (isNameValid(name)) isNameExtracted = true;
            } else if (c == '@' && !isNameExtracted) {
                name.setLength(0);
                inName = true;
            } else if (inName) {
                name.append(c);
            }

            if (c == '*' && !isAgeExtracted && inAge) {
                inAge = false;
                if (isAgeValid(age)) isAgeExtracted = true;
            } else if (c == '#' && !isAgeExtracted) {
                age.setLength(0);
                inAge = true;
            } else if (inAge) {
                age.append(c);
            }
        }

        return format.formatted(name, Integer.parseInt(age.toString()));
    }

    private boolean isNameValid(StringBuilder name) {
        for (char c : name.toString().toCharArray()) if (c < 65 || (90 < c && c < 97) || 122 < c) return false;
        return true;
    }
    private boolean isAgeValid(StringBuilder name) {
        for (char c : name.toString().toCharArray()) if (c < 48 || 57 < c) return false;
        return true;
    }
}
