package exam022020aug09;

import java.util.*;
import java.util.stream.Collectors;

class Pr03PlantDiscovery {

    private class Plant {
        private String name;
        private int rarity;
        private List<Integer> rating;

        Plant(String name, int rarity) {
            this.name = name;
            this.rarity = rarity;
            rating = new ArrayList<>();
        }

        String getName() {
            return name;
        }

        int getRarity() {
            return rarity;
        }

        List<Integer> getRating() {
            return rating;
        }

        void setRarity(int rarity) {
            this.rarity = rarity;
        }

        @Override
        public String toString() {
            return "%s; Rarity: %d; Rating: %.2f".formatted(
                    this.name,
                    this.rarity,
                    this.rating.stream()
                            .mapToDouble(Double::valueOf)
                            .average()
                            .orElse(0));
        }
    }

    void main() {
        Map<String, Plant> plantsByName = readPlants();
        String input = IO.readln();

        while (!"Exhibition".equals(input)) {
            String[] split = input.split(":\\s");
            String command = split[0];
            String[] params = split[1].split("\\s-\\s");

            switch (command) {
                case "Rate":
//                    Rate: {plant} - {rating}
                    ratePlant(plantsByName, params[0], Integer.parseInt(params[1]));
                    break;
                case "Update":
//                    Update: {plant} - {new_rarity}
                    updatePlantRarity(plantsByName, params[0], Integer.parseInt(params[1]));
                    break;
                case "Reset":
//                    Reset: {plant}
                    resetPlantRating(plantsByName, split[1]);
                    break;
            }

            input = IO.readln();
        }

        IO.println("Plants for the exhibition:");
        IO.println(plantsByName.values().stream()
                .map(p -> "- %s".formatted(p.toString()))
                .collect(Collectors.joining(System.lineSeparator()))
        );
    }

    private void resetPlantRating(Map<String, Plant> plantsByName, String plantName) {
        Plant plant = plantsByName.get(plantName);
        if (plant == null) IO.println("error");
        else plant.getRating().clear();
    }

    private void updatePlantRarity(Map<String, Plant> plantsByName, String plantName, int rarity) {
        Plant plant = plantsByName.get(plantName);
        if (plant == null) IO.println("error");
        else plant.setRarity(rarity);
    }

    private void ratePlant(Map<String, Plant> plantsByName, String plantName, int rating) {
        Plant plant = plantsByName.get(plantName);
        if (plant == null) IO.println("error");
        else plant.getRating().add(rating);
    }

    private Map<String, Plant> readPlants() {
        Map<String, Plant> plantsByName = new LinkedHashMap<>();
        int count = Integer.parseInt(IO.readln());

        for (int p = 0; p < count; p++) {
            String[] split = IO.readln().split("<->");
            String name = split[0];
            int rarity = Integer.parseInt(split[1]);
            plantsByName.putIfAbsent(name, new Plant(name, rarity));
            plantsByName.get(name).setRarity(rarity);
        }

        return plantsByName;
    }
}
