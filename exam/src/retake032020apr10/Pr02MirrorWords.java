package retake032020apr10;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

class Pr02MirrorWords {
    void main() {
        String regex = "([@#])(?<first>[A-Za-z]{3,})\\1\\1(?<second>[A-Za-z]{3,})\\1";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(IO.readln());

        int validPairsCount = 0;
        Map<String, String> mirrorPairs = new LinkedHashMap<>();


        while (matcher.find()) {
            validPairsCount++;
            String first = matcher.group("first");
            String second = matcher.group("second");
            String secondReversed = new StringBuilder(second).reverse().toString();
            if (first.equals(secondReversed)) mirrorPairs.putIfAbsent(first, second);
        }

        if (validPairsCount == 0) IO.println("No word pairs found!");
        else IO.println("%d word pairs found!".formatted(validPairsCount));

        if (mirrorPairs.isEmpty()) IO.println("No mirror words!");
        else IO.println("The mirror words are:\n%s"
                .formatted(mirrorPairs.entrySet().stream()
                        .map(e -> "%s <=> %s".formatted(e.getKey(), e.getValue()))
                        .collect(Collectors.joining(", "))));
    }
}

