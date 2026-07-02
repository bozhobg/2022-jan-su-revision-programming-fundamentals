package exercise;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

class Ex02Race {

    void main() {
        Map<String, Integer> participantDistance = extractData(Arrays.stream(IO.readln().split(", ")) .toList());

        String[] winners = participantDistance.entrySet().stream()
                .sorted((e1, e2) -> Integer.compare(e2.getValue(), e1.getValue()))
                .limit(3)
                .map(Map.Entry::getKey)
                .toArray(String[]::new);

        IO.println("""
                1st place: %s
                2nd place: %s
                3rd place: %s""".formatted(winners)); // passing varargs as an array?
    }

    Map<String, Integer> extractData(List<String> participants) {
        final String regexName = "[A-Z]|[a-z]";
        Pattern patternName = Pattern.compile(regexName);
        final String regexDigits = "\\d";
        Pattern patternDigits = Pattern.compile(regexDigits);

        String input = IO.readln();
        Map<String, Integer> participantDistance = new HashMap<>();

        while (!"end of race".equals(input)) {
            String extractedName = extractName(patternName.matcher(input));
            int extractedSum = extractDigitSum(patternDigits.matcher(input));

            if (participants.contains(extractedName)) {
                participantDistance.putIfAbsent(extractedName, 0);
                participantDistance.put(extractedName, participantDistance.get(extractedName) + extractedSum);
            }

            input = IO.readln();
        }

        return participantDistance;
    }

    private int extractDigitSum(Matcher matcherDigits) {
        int sum = 0;
        while (matcherDigits.find()) sum += Integer.parseInt(matcherDigits.group());
        return sum;
    }

    private String extractName(Matcher matcherName) {
        StringBuilder name = new StringBuilder();
        while (matcherName.find()) name.append(matcherName.group());
        return name.toString();
    }
}
