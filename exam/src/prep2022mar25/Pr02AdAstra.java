package prep2022mar25;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

class Pr02AdAstra {

    private class Food {
        private String name;
        private String bestBefore;
        private int nutrition;

        Food(String name, String bestBefore, int nutrition) {
            this.name = name;
            this.bestBefore = bestBefore;
            this.nutrition = nutrition;
        }

        int getNutrition() {
            return this.nutrition;
        }

        @Override
        public String toString() {
            return "Item: %s, Best before: %s, Nutrition: %d"
                    .formatted(this.name, this.bestBefore, this.nutrition);
        }
    }

    void main() {
        String input = IO.readln();
        String regex = "([|#])(?<name>[A-Za-z\\s]+)\\1(?<date>(?<day>\\d{2})\\/(?<month>\\d{2})\\/(?<year>\\d{2}))\\1(?<calories>[01]?\\d{1,4})\\1";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(input);
        List<Food> foodList = new ArrayList<>();

        while (matcher.find()) {
            foodList.add(new Food(
                    matcher.group("name"),
                    matcher.group("date"),
                    Integer.parseInt(matcher.group("calories")))
            );
        }

        int totalNutrition = foodList.stream()
                .mapToInt(Food::getNutrition)
                .sum();

        IO.println("You have food to last you for: %d days!".formatted(totalNutrition / 2_000));
        foodList.forEach(IO::println);
    }
}
