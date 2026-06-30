package lab;

import java.util.Arrays;
import java.util.Objects;
import java.util.stream.Collectors;

class Lab02RepeatString {

    void main() {
        String[] split = IO.readln().split(" ");
        StringBuilder sb = new StringBuilder();
        for (String s : split) sb.repeat(s, s.length());
        IO.println(sb);
    }
}
