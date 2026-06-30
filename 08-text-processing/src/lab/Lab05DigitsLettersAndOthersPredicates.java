package lab;

import java.util.function.Predicate;

class Lab05DigitsLettersAndOthersPredicates {

    void main() {
        char[] input = IO.readln().toCharArray();

        StringBuilder digits = new StringBuilder();
        StringBuilder letters = new StringBuilder();
        StringBuilder others = new StringBuilder();

        Predicate<Character> isDigit = c -> 48 <= c && c <= 58;
        Predicate<Character> isLetter = c -> (65 <= c && c <= 90) || (97 <= c && c <= 122);
//        Predicate<Character> isOther = c -> !isDigit.test(c) && !isLetter.test(c);

        for (Character c : input) {
            if (isDigit.test(c)) digits.append(c);
            else if (isLetter.test(c)) letters.append(c);
            else others.append(c);
        }

        IO.println(digits);
        IO.println(letters);
        IO.println(others);
    }
}
