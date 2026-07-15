package exam052020apr04;

class Pr01ActivationKeys {
    void main() {
        StringBuilder rawKey = new StringBuilder(IO.readln());
        String input = IO.readln();

        while (!"Generate".equals(input)) {
            String[] split = input.split(">>>");
            String command = split[0];

            switch (command) {
                case "Contains":
//                    Contains>>>{substring}
                    containsSubstring(rawKey, split[1]);
                    break;
                case "Flip":
//                    Flip>>>Upper/Lower>>>{startIndex}>>>{endIndex}"
                    changeCase(rawKey, split[1], Integer.parseInt(split[2]), Integer.parseInt(split[3]));
                    break;
                case "Slice":
//                    Slice>>>{startIndex}>>>{endIndex}
                    deleteBetweenIndies(rawKey, Integer.parseInt(split[1]), Integer.parseInt(split[2]));
                    break;
            }

            input = IO.readln();
        }

        IO.println("Your activation key is: %s".formatted(rawKey));
    }

    private void deleteBetweenIndies(StringBuilder rawKey, int startIndex, int endIndex) {
        rawKey.delete(startIndex, endIndex);
        IO.println(rawKey);
    }

    private void changeCase(StringBuilder rawKey, String charCase, int startIndex, int endIndex) {
        String substring = rawKey.substring(startIndex, endIndex);
        switch (charCase) {
            case "Upper":
                substring = substring.toUpperCase();
                break;
            case "Lower":
                substring = substring.toLowerCase();
                break;
        }
        rawKey.replace(startIndex, endIndex, substring);
        IO.println(rawKey);
    }

    private void containsSubstring(StringBuilder rawKey, String substring) {
        IO.println(rawKey.indexOf(substring) != -1
                ? "%s contains %s".formatted(rawKey, substring)
                : "Substring not found!");
    }
}
