package more;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

class More03PostOffice {

    void main() {
        String[] split = IO.readln().split("\\|");
        String capitals = extractCapitalLetters(split[0]);
        Map<Character, Integer> startingLettersWithWordLength = getStartingLettersWithWordLength(split[1], capitals);
        getWords(split[2], startingLettersWithWordLength).forEach(IO::println);
    }

    private List<String> getWords(String thirdPart, Map<Character, Integer> startingLettersWithWordLength) {

        return Arrays.stream(thirdPart.split("\\s+"))
                .filter(w -> {
                    char startingLetter = w.charAt(0);
                    return startingLettersWithWordLength.containsKey(w.charAt(0))
                            && w.length() == startingLettersWithWordLength.get(startingLetter);
                })
                .collect(Collectors.toList());
    }

    private Map<Character, Integer> getStartingLettersWithWordLength(String secondPart, String startingLetters) {
        String regex = "(\\d{2}):(\\d{2})";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(secondPart);
        Map<Character, Integer> startingLettersWithWordLength = new TreeMap<>();

        while (matcher.find()) {
            Character c = (char) Integer.parseInt(matcher.group(1));
            int length = Integer.parseInt(matcher.group(2)) + 1;

            if (isCharContained(c, startingLetters) && (0 < length && length <= 20)) {
                startingLettersWithWordLength.put(c, length);
            }
        }

        return startingLettersWithWordLength;
    }

    private boolean isCharContained(Character c, String string) {
        Pattern pattern = Pattern.compile(c.toString());
        Matcher matcher = pattern.matcher(string);
        return matcher.find();
    }

    private String extractCapitalLetters(String firstPart) {
        String regex = "([#$%*&])([A-Z]+)\\1";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(firstPart);
        matcher.find();

        return matcher.group(2);
    }
}
