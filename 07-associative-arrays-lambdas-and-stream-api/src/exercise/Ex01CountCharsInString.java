package exercise;

import java.util.LinkedHashMap;
import java.util.Map;

class Ex01CountCharsInString {

    void main() {
        String input = IO.readln();
        LinkedHashMap<Character, Integer> charCount = new LinkedHashMap<>();

        for (char c : input.toCharArray()) {
            if (c == ' ') continue;

            charCount.putIfAbsent(c, 0);
            charCount.put(c, charCount.get(c) + 1);
        }

        charCount.forEach((k, v) -> IO.println("%s -> %d".formatted(k, v)));
    }
}
