package lab;

import java.util.Arrays;

class Lab04WordFilter {

    void main() {

        Arrays.stream(IO.readln().split("\\s+"))
                .filter(e -> e.length() % 2 == 0)
//                .toArray(String[]::new); // Otherwise returns Object[]
                .forEach(IO::println);

    }
}
