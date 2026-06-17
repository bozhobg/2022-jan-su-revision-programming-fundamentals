package lab;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

class Lab02WordSynonyms {
    void main() {
        int words = Integer.parseInt(IO.readln());
        LinkedHashMap<String, List<String>> wordSynonyms = new LinkedHashMap<>();

        for (int w = 0; w < words; w++) {
            String word = IO.readln();
            String synonym = IO.readln();

            wordSynonyms.putIfAbsent(word, new ArrayList<>());
            wordSynonyms.get(word).add(synonym);
        }

        for (Map.Entry<String, List<String>> entry : wordSynonyms.entrySet()) {
            IO.println("%s - %s".formatted(
                    entry.getKey(),
                    String.join(", ", entry.getValue()))
            );
        }
    }
}
