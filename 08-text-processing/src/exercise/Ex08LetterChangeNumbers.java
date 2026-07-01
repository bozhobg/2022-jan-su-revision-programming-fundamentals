package exercise;

import java.util.Arrays;

class Ex08LetterChangeNumbers {

    void main() {

        IO.println("%.2f".formatted(
                Arrays.stream(IO.readln().split("\\s+"))
                        .map(StringBuilder::new)
                        .map(this::operateOnNumber)
                        .mapToDouble(Double::valueOf)
                        .sum())
        );
    }

    private int getPositionInAlphabet(char c) {
        return (int) Character.toUpperCase(c) - 64;
    }

    private double operateWithFirstChar(char c, double number) {
        if (Character.isUpperCase(c)) return number / getPositionInAlphabet(c);
        else if (Character.isLowerCase(c)) return number * getPositionInAlphabet(c);
        else throw new IllegalArgumentException();
    }

    private double operateWithLastChar(char c, double number) {
        if (Character.isUpperCase(c)) return number - getPositionInAlphabet(c);
        else if (Character.isLowerCase(c)) return number + getPositionInAlphabet(c);
        else throw new IllegalArgumentException();
    }

    private double operateOnNumber(StringBuilder s) {
        char first = s.charAt(0);
        int lastIndex = s.length() - 1;
        char last = s.charAt(lastIndex);
        double number = Double.parseDouble(s.substring(1, lastIndex));

        return operateWithLastChar(
                last,
                operateWithFirstChar(first, number)
        );
    }
}
