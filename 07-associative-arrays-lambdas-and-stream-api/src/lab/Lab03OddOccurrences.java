package lab;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Lab03OddOccurrences {

    void main() {
        String[] data = IO.readln().split("\\s+");
        LinkedHashMap<String, Integer> wordOccurrences = new LinkedHashMap<>();

        for (String s : data) {
            String key = s.toLowerCase();
            wordOccurrences.putIfAbsent(key, 0);
            wordOccurrences.put(key, wordOccurrences.get(key) + 1);
        }

        printOddOccurrencesForEach(wordOccurrences);
    }

    private void printOddOccurrencesForEach(LinkedHashMap<String, Integer> wordOccurrences) {
        List<String> oddsList = new ArrayList<>();

        for (var entry : wordOccurrences.entrySet()) {
            if (entry.getValue() % 2 != 0) oddsList.add(entry.getKey());
        }

        IO.println(String.join(", ", oddsList));
    }

    void printOddOccurrencesStreamApi(LinkedHashMap<String, Integer> wordOccurrences) {

        IO.println(wordOccurrences.entrySet().stream()
                .filter(e -> e.getValue() % 2 != 0)
                .map(Map.Entry::getKey)
                .collect(Collectors.joining(", ")));
    }
}
