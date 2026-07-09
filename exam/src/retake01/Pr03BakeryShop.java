package retake01;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

class Pr03BakeryShop {

    void main() {
        String input = IO.readln();
        Map<String, Integer> foodsQuantity = new LinkedHashMap<>();
        int[] totalQuantitySold = {0};

        while (!"Complete".equals(input)) {
            String[] split = input.split("\\s+");
            String command = split[0];
            int inputQuantity = Integer.parseInt(split[1]);
            String inputFood = split[2];

            switch (command) {
                case "Receive":
//                    "Receive {inputQuantity} {inputFood}":
                    foodsQuantity.merge(inputFood, inputQuantity, Integer::sum);
                    break;
                case "Sell":
//                    "Sell {inputQuantity} {inputFood}":
                    Integer quantity = foodsQuantity.get(inputFood);
                    if (quantity == null) {
                        IO.println("You do not have any %s.".formatted(inputFood));
                    } else {
                        foodsQuantity.merge(inputFood, inputQuantity, (oldValue, newValue) -> {
                            int compareToValues = oldValue.compareTo(newValue);

                            if (compareToValues >= 0) {
                                totalQuantitySold[0] += newValue;
                                IO.println("You sold %d %s.".formatted(inputQuantity, inputFood));
                                if (compareToValues == 0) return null;
                                else return oldValue - newValue;
                            } else {
                                totalQuantitySold[0] += quantity;
                                IO.println("There aren't enough %s. You sold the last %d of them."
                                        .formatted(inputFood, quantity));
                                return null;
                            }
                        });
                    }
                    break;
            }

            input = IO.readln();
        }

        IO.println(foodsQuantity.entrySet().stream()
                .map(e -> "%s: %d".formatted(e.getKey(), e.getValue()))
                .collect(Collectors.joining(System.lineSeparator())));
        IO.println("All sold: %d goods".formatted(totalQuantitySold[0]));
    }
}
