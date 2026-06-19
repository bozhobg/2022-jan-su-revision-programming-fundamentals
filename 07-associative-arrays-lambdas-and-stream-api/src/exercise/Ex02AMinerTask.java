package exercise;

import java.util.LinkedHashMap;

class Ex02AMinerTask {

    void main() {
        LinkedHashMap<String, Integer> resourceCount = new LinkedHashMap<>();
        String input = IO.readln();

        while (!"stop".equals(input)) {
            int count = Integer.parseInt(IO.readln());

            resourceCount.putIfAbsent(input, 0);
            resourceCount.put(input, resourceCount.get(input) + count);

            input = IO.readln();
        }

        resourceCount.forEach((k, v) -> IO.println("%s -> %d".formatted(k, v)));
    }
}
