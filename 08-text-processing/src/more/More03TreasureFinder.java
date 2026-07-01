package more;

import java.util.Arrays;

class More03TreasureFinder {

    void main() {
        int[] keys = Arrays.stream(IO.readln().split("\\s+"))
                .mapToInt(Integer::parseInt)
                .toArray();
        String input = IO.readln();
        final String formatter = "Found %s at %s";

        while (!"find".equals(input)) {
            String decrypted = decryptLine(keys, input);
            String treasure = extractDataBetweenChars(decrypted, '&', '&');
            String coordinates = extractDataBetweenChars(decrypted, '<', '>');

            IO.println(formatter.formatted(treasure, coordinates));

            input = IO.readln();
        }
    }

    private String extractDataBetweenChars(String string, char startingWith, char endingWith) {
//        <...>
        int startIndex = -1;
        int endIndex = -1;

        for (int i = 0; i < string.length(); i++) {
            char c = string.charAt(i);

            if (c == startingWith && startIndex < 0) startIndex = i + 1;
            else if (c == endingWith && startIndex >= 0) {
                endIndex = i;
                break;
            }

        }

        return string.substring(startIndex, endIndex);
    }

    private String getTreasure(String decrypted) {
//        method for just between &...&
        int startIndex = -1;
        int endIndex = -1;

        for (int i = 0; i < decrypted.length(); i++) {
            char c = decrypted.charAt(i);
            if (c == '&') {
                if (startIndex < 0) startIndex = i + 1;
                else {
                    endIndex = i;
                    break;
                }
            }
        }

        return decrypted.substring(startIndex, endIndex);
    }

    private String decryptLine(int[] keys, String line) {
        StringBuilder result = new StringBuilder();

        for (int k = 0, i = 0; i < line.length(); k++, i++) {
            if (k == keys.length) k = 0;
            char c = line.charAt(i);
            result.append((char ) ((int) c - keys[k]));
        }

        return result.toString();
    }
}
