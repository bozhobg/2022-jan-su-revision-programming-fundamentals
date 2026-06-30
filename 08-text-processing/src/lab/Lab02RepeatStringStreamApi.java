package lab;

import java.util.Arrays;
import java.util.stream.Collectors;

class Lab02RepeatStringStreamApi {
    void main() {
        String[] split = IO.readln().split(" ");
        IO.println(Arrays.stream(split)
                .flatMap(s -> Arrays.stream(repeatString(s)))
                .collect(Collectors.joining("")));
    }

    String[] repeatString(String s) {
        String[] repeated = new String[s.length()];
        Arrays.fill(repeated, s);
        return repeated;
    }
}
