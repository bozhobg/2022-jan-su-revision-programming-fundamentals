package exercise;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

class Ex05NetherRealms {

    class Demon {
        private String name;
        private int health;
        private double damage;

        Demon(String name, int health, double damage) {
            this.name = name;
            this.health = health;
            this.damage = damage;
        }

        String getName() {
            return this.name;
        }

        int getHealth() {
            return this.health;
        }

        double getDamage() {
            return this.damage;
        }

        @Override
        public String toString() {
            return "%s - %d health, %.2f damage".formatted(this.getName(), this.getHealth(), this.getDamage());
        }
    }

    void main() {
        List<Demon> demons = readData();
        printDemons(demons);
    }

    private void printDemons(List<Demon> demons) {
        demons.forEach(IO::println);
    }

    private List<Demon> readData() {
//        input: {demon name}, {demon name}, … {demon name}

        return Arrays.stream(IO.readln().split(", "))
                .map(this::extractDemon)
                .collect(Collectors.toList());
    }

    private Demon extractDemon(String input) {
        return new Demon(input, getHealth(input), getDamage(input));
    }

    private double getDamage(String input) {
        double damage = 0;

        String regexDamage = "[+-]?\\d+(\\.\\d+)?";
        Pattern patternDamage = Pattern.compile(regexDamage);
        Matcher matcherDamage = patternDamage.matcher(input);
        while (matcherDamage.find()) damage += Double.parseDouble(matcherDamage.group());

        String regexMultiplier = "\\*";
        Pattern patternMultiplier = Pattern.compile(regexMultiplier);
        Matcher matcherMultiplier = patternMultiplier.matcher(input);
        while (matcherMultiplier.find()) damage *= 2;

        String regexDivider = "\\/";
        Pattern patternDivider = Pattern.compile(regexDivider);
        Matcher matcherDivider = patternDivider.matcher(input);
        while (matcherDivider.find())  damage /= 2;

        return damage;
    }

    private int getHealth(String input) {
        int health = 0;
        String regex = "[^\\-+*/0-9.]";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(input);

        while (matcher.find()) health += (int) matcher.group().charAt(0);

        return health;
    }
}
