package exercise;

import java.util.LinkedHashMap;
import java.util.stream.Collectors;

class Ex10SoftUniExamResults {

    void main() {
//        {username}-{language}-{points}
//        {username}-banned

        String input = IO.readln();
        LinkedHashMap<String, Integer> userPoints = new LinkedHashMap<>();
        LinkedHashMap<String, Integer> languageSubmissions = new LinkedHashMap<>();

        while (!"exam finished".equals(input)) {
            String[] split = input.split("-");
            String inputUser = split[0];

            if ("banned".equals(split[1])) {
                userPoints.remove(inputUser);
            } else {
                String inputLanguage = split[1];
                Integer inputPoints = Integer.parseInt(split[2]);

                if (!userPoints.containsKey(inputUser)) {
                    userPoints.put(inputUser, inputPoints);
                } else {
                    Integer existingPoints = userPoints.get(inputUser);
                    if (existingPoints < inputPoints) userPoints.put(inputUser, inputPoints);
                }

                languageSubmissions.putIfAbsent(inputLanguage, 0);
                languageSubmissions.put(inputLanguage, languageSubmissions.get(inputLanguage) + 1);
            }

            input = IO.readln();
        }

        IO.println("Results:\n"
                + userPoints.entrySet().stream()
                .map(e -> "%s | %s".formatted(e.getKey(), e.getValue()))
                .collect(Collectors.joining("\n")));
        IO.println("Submissions:\n"
                + languageSubmissions.entrySet().stream()
                .map(e -> "%s - %d".formatted(e.getKey(), e.getValue()))
                .collect(Collectors.joining("\n")));
    }
}
