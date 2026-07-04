package exercise;

import java.lang.reflect.Array;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

class Ex04StartEnigma {

    final private String keyAttacked = "Attacked";
    final private String keyDestroyed = "Destroyed";

    void main() {
        String[] decrypted = decryptData(readData());
        printExtracted(extractData(decrypted));
    }

    private void printExtracted(Map<String, List<String>> attacksWithPlanets) {
        final String attackTypeFormat = "%s planets: %d%s";
        final String planetFormat = "-> %s";

        for (Map.Entry<String, List<String>> type : attacksWithPlanets.entrySet()) {
            int count = type.getValue().size();
            IO.println(attackTypeFormat.formatted(
                    type.getKey(),
                    count,
                    count == 0
                            ? ""
                            : "\n" + type.getValue().stream()
                            .sorted()
                            .map(planetFormat::formatted)
                            .collect(Collectors.joining(System.lineSeparator())))
            );
        }
    }

    private Map<String, List<String>> extractData(String[] decryptedLines) {
        Map<String, List<String>> attackTypePlanets = new TreeMap<>();

        attackTypePlanets.put(keyAttacked, new ArrayList<>());
        attackTypePlanets.put(keyDestroyed, new ArrayList<>());

        String regex = "^[^@!:>-]*@(?<planet>[A-Z][a-z]+)[^@!:>-]*:(?<population>\\d+)[^@!:>-]*!(?<attackType>[DA])![^@!:>-]*->(?<soldiers>\\d+)[^@!:>-]*$";
        Pattern pattern = Pattern.compile(regex, Pattern.MULTILINE);

        for (String dl : decryptedLines) {
            Matcher matcher = pattern.matcher(dl);

            while (matcher.find()) {
                String planet = matcher.group("planet");
                String attack = "";

                switch (matcher.group("attackType")) {
                    case "A":
                        attack = "Attacked";
                        break;
                    case "D":
                        attack = "Destroyed";
                        break;
                }

                attackTypePlanets.get(attack).add(planet);
            }
        }

        return attackTypePlanets;
    }

    private String[] decryptData(String[] lines) {
        Pattern pattern = Pattern.compile("[star]", Pattern.CASE_INSENSITIVE);

        for (int r = 0; r < lines.length; r++) {
            char[] line = lines[r].toCharArray();
            Matcher matcher = pattern.matcher(String.valueOf(line));
            int count = 0;

            while (matcher.find()) count++;
            for (int c = 0; c < line.length; c++) line[c] = (char) ((int) line[c] - count);

            lines[r] = String.valueOf(line);
        }

        return lines;
    }

    private String[] readData() {
        int count = Integer.parseInt(IO.readln());

        return Stream.generate(IO::readln)
                .limit(count)
                .toArray(String[]::new);
    }
}
