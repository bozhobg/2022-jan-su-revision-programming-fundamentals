package more;

import java.util.Arrays;

class More04UtilParseToCode {

    void main() {
        String copied = """
                        A 	.-
                        B 	-...
                        C 	-.-.
                        D 	-..
                        E 	.
                        F 	..-.
                        G 	--.
                        H 	....
                        I 	..
                        J 	.---
                        K 	-.-
                        L 	.-..
                        M 	--
                        N 	-.
                        O 	---
                        P 	.--.
                        Q 	--.-
                        R 	.-.
                        S 	...
                        T 	-
                        U 	..-
                        V 	...-
                        W 	.--
                        X 	-..-
                        Y 	-.--
                        Z 	--..
                        """;

        String formatter = "case \"%s\" -> '%s';";

        Arrays.stream(copied.split("\n"))
                .flatMap(s -> Arrays.stream(s.trim().split("\n")))
                .map(l -> {
                    String[] split = l.split("\\s+");
//                    return String.format(formatter, split[1], split[0]);
                    return formatter.formatted(split[3], split[0]); // previously formatted just a part
                })
                .forEach(IO::println);
    }
}
