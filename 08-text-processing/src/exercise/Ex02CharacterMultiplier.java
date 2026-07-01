package exercise;

import java.util.Arrays;

class Ex02CharacterMultiplier {

    void main() {
        char[][] pair = Arrays.stream(IO.readln().split("\\s"))
                .map(String::toCharArray)
                .toArray(char[][]::new);
        int sum = 0;

        for (int c = 0; c < Math.max(pair[0].length, pair[1].length); c++) {
            if (pair[0].length <= c) sum +=  pair[1][c];
            else if (pair[1].length <= c) sum +=  pair[0][c];
            else sum += (int) pair[0][c] * (int) pair[1][c];
        }

        IO.println(sum);
    }
}
