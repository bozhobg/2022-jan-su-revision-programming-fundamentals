package exam052020apr04;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

class Pr02EmojiDetector {
    void main() {
        String input = IO.readln();
        long coolnessThreshold = getCoolnessThreshold(input);
        List<String> emojis = getValidEmojis(input);
        IO.println("Cool threshold: %d".formatted(coolnessThreshold));
        IO.println("%d emojis found in the text. The cool ones are:\n%s"
                .formatted(emojis.size(), emojis.stream()
                        .filter(e -> this.getEmojiCoolness(e) >= coolnessThreshold)
                        .collect(Collectors.joining(System.lineSeparator())))
        );
    }

    private long getEmojiCoolness(String emoji) {
        long coolness = 0;
        for (int i = 2; i < emoji.length() - 2; i++) coolness += (long) emoji.charAt(i);
        return coolness;
    }

    private List<String> getValidEmojis(String input) {
        String regex = "(?<emoji>(?<surround>(::)|(\\*\\*))[A-Z][a-z]{2,}\\k<surround>)";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(input);
        List<String> emojis = new ArrayList<>();
        while (matcher.find()) emojis.add(matcher.group("emoji"));
        return emojis;
    }

    private long getCoolnessThreshold(String input) {
        long coolnessThreshold = 1;
        String regex = "\\d";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(input);

        while (matcher.find()) coolnessThreshold *= Integer.parseInt(matcher.group());

        return coolnessThreshold;
    }
}
