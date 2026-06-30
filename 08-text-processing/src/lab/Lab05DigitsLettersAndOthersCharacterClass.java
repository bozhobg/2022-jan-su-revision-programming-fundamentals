package lab;

import java.util.function.Predicate;

class Lab05DigitsLettersAndOthersCharacterClass {

    void main() {
        char[] input = IO.readln().toCharArray();

        StringBuilder digits = new StringBuilder();
        StringBuilder letters = new StringBuilder();
        StringBuilder others = new StringBuilder();

        for (Character c : input) {
            if (Character.isDigit(c)) digits.append(c);
            else if (Character.isLetter(c)) letters.append(c);
            else others.append(c);
        }

        IO.println(digits);
        IO.println(letters);
        IO.println(others);
    }
}
