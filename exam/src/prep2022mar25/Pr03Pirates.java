package prep2022mar25;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

class Pr03Pirates {

    private class City {
        private String name;
        private int population;
        private int gold;

        City(String name, int population, int gold) {
            this.name = name;
            this.population = population;
            this.gold = gold;
        }

        String getName() {
            return name;
        }

        int getPopulation() {
            return population;
        }

        int getGold() {
            return gold;
        }

        public void setGold(int gold) {
            this.gold = gold;
        }

        public void setPopulation(int population) {
            this.population = population;
        }

        void increaseResources(int population, int gold) {
            this.population += population;
            this.gold += gold;
        }
    }

    void main() {
        Map<String, City> mapCities = readCities();
        readCommands(mapCities);
        printFinalOutput(mapCities);
    }

    private void printFinalOutput(Map<String, City> mapCities) {
        if (mapCities.isEmpty()) {
            IO.println("Ahoy, Captain! All targets have been plundered and destroyed!");
            return;
        }

        IO.println("Ahoy, Captain! There are %d wealthy settlements to go to:".formatted(mapCities.size()));
        final String cityFormat = "%s -> Population: %d citizens, Gold: %d kg";
        IO.println(mapCities.values().stream()
                .map(c -> cityFormat.formatted(c.getName(), c.getPopulation(), c.getGold()))
                .collect(Collectors.joining(System.lineSeparator())));
    }

    private void readCommands(Map<String, City> mapCities) {
        String input = IO.readln();

        while (!"End".equals(input)) {
            String[] split = input.split("=>");
            String command = split[0];

            switch (command) {
                case "Plunder":
//                    "Plunder=>{town}=>{people}=>{gold}"
                    plunderCity(mapCities, split[1], Integer.parseInt(split[2]), Integer.parseInt(split[3]));
                    break;
                case "Prosper":
//                    "Prosper=>{town}=>{gold}"
                    prosperCity(mapCities, split[1], Integer.parseInt(split[2]));
                    break;
            }

            input = IO.readln();
        }
    }

    private void prosperCity(Map<String, City> mapCities, String cityName, int gold) {
        City city = mapCities.get(cityName);
        if (city == null) return;
        if (gold < 0) {
            IO.println("Gold added cannot be a negative number!");
            return;
        }

        city.setGold(city.getGold() + gold);

        IO.println("%d gold added to the city treasury. %s now has %d gold."
                .formatted(gold, city.getName(), city.getGold()));
    }

    private void plunderCity(Map<String, City> mapCities, String cityName, int population, int gold) {
        City city = mapCities.get(cityName);
        if (city == null) return;

        IO.println("%s plundered! %d gold stolen, %d citizens killed."
                .formatted(cityName, gold, population));

        city.setGold(city.getGold() - gold);
        city.setPopulation(city.getPopulation() - population);

        if (city.getGold() <= 0 || city.getPopulation() <= 0) {
            mapCities.remove(cityName);
            IO.println("%s has been wiped off the map!".formatted(cityName));
        }
    }

    private Map<String, City> readCities() {
        String input = IO.readln();
        Map<String, City> mapCities = new LinkedHashMap<>();

        while (!"Sail".equals(input)) {
            String[] data = input.split("\\|\\|");
            String name = data[0];
            int population = Integer.parseInt(data[1]);
            int gold = Integer.parseInt(data[2]);

            City existingCity = mapCities.get(name);

            if (existingCity == null) mapCities.put(name, new City(name, population, gold));
            else existingCity.increaseResources(population, gold);

            input = IO.readln();
        }

        return mapCities;
    }
}
