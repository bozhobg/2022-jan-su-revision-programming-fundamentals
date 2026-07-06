package more;

import java.util.HashSet;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

class More02RageQuit {

    void main() {
        String output = getOutput(IO.readln());

        IO.println("Unique symbols used: %s".formatted(getUniqueSymbolsCount(output)));
        IO.println(output);
    }

    private String getOutput(String input) {
        String regex = "(?<string>\\D+)(?<repeat>\\d+)";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(input);
        StringBuilder output = new StringBuilder();

        while (matcher.find()) output.repeat(
                matcher.group("string").toUpperCase(),
                Integer.parseInt(matcher.group("repeat")));

        return output.toString();
    }

    private int getUniqueSymbolsCount(String string) {
        Set<Character> uniqueCharacters = new HashSet<>();
        for (char c : string.toCharArray()) uniqueCharacters.add(Character.toUpperCase(c));
        return uniqueCharacters.size();
    }
}
