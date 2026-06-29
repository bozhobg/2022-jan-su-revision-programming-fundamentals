package more;

import java.util.*;

class More04SnowWhiteDwarfClass {

    static class Dwarf {
        private String name;
        private Map<String, Integer> colorWithPhysics;

        Dwarf(String name) {
            this.name = name;
            colorWithPhysics = new LinkedHashMap<>();
        }

        public String getName() {
            return name;
        }

        public Map<String, Integer> getColorWithPhysics() {
            return colorWithPhysics;
        }
    }

    void main() {
        Map<String, Map<String, Dwarf>> colorsWithDwarves = readData();
        printDwarves(colorsWithDwarves);
    }

    private void printDwarves(Map<String, Map<String, Dwarf>> colorsWithDwarves) {
//        ({hatColor}) {name} <-> {physics}
        final String formatter = "(%s) %s <-> %d";

        colorsWithDwarves.entrySet().stream()
                .flatMap(e -> {
                    String color = e.getKey();
                    return e.getValue().values().stream()
                            .map(d -> new AbstractMap.SimpleEntry<>(color, d));
                })
                .sorted((cd1, cd2) -> {
                    Map.Entry<String, Integer> cd1ColorToPhysics = cd1.getValue().getColorWithPhysics().entrySet().stream()
                            .max((e1, e2) -> e1.getValue().compareTo(e2.getValue()))
                            .orElseThrow();
                    Map.Entry<String, Integer> cd2ColorToPhysics = cd2.getValue().getColorWithPhysics().entrySet().stream()
                            .max((e1, e2) -> e1.getValue().compareTo(e2.getValue()))
                            .orElseThrow();

                    int resultCompare = cd2ColorToPhysics.getValue().compareTo(cd1ColorToPhysics.getValue());

                    if (resultCompare == 0) {
                        int c1Size = colorsWithDwarves.get(cd1.getKey()).size();
                        int c2Size = colorsWithDwarves.get(cd2.getKey()).size();

                        return Integer.compare(c2Size, c1Size);
                    }

                    return resultCompare;
                })
                .forEach(e -> IO.println(
                        formatter.formatted(
                                e.getKey(),
                                e.getValue().getName(),
                                e.getValue().getColorWithPhysics().get(e.getKey())))
                );

    }

    private Map<String, Map<String, Dwarf>> readData() {
        Map<String, Map<String, Dwarf>> colorsWithDwarves = new LinkedHashMap<>();
        String input = IO.readln();

        while (!"Once upon a time".equals(input)) {
//            Peter <:> Red <:> 2000
            String[] data = input.split(" <:> ");
            String inputName = data[0];
            String inputHatColor = data[1];
            Integer inputPhysics = Integer.valueOf(data[2]);

            colorsWithDwarves.putIfAbsent(inputHatColor, new LinkedHashMap<>());
            Optional<Dwarf> optDwarf = findDwarf(inputName, colorsWithDwarves);
            Dwarf updatedDwarf;

//            TODO: separate logic: 1. create and update Dwarf 2. update color map

            if (optDwarf.isEmpty()) {
                Dwarf newDwarf = new Dwarf(inputName);
                newDwarf.getColorWithPhysics().put(inputHatColor, inputPhysics);
                updatedDwarf = newDwarf;
            } else {
                Dwarf existingDwarf = optDwarf.get();
                Map<String, Integer> colorWithPhysics = existingDwarf.getColorWithPhysics();

                if (colorWithPhysics.containsKey(inputHatColor)) {
                    Integer existingColorPhysics = colorWithPhysics.get(inputHatColor);

                    if (existingColorPhysics == null) colorWithPhysics.put(inputHatColor, inputPhysics);
                    else if (existingColorPhysics < inputPhysics) colorWithPhysics.put(inputHatColor, inputPhysics);
                } else {
                    colorWithPhysics.put(inputHatColor, inputPhysics);
                }

                updatedDwarf = existingDwarf;
            }

            colorsWithDwarves.get(inputHatColor).put(updatedDwarf.getName(), updatedDwarf);

            input = IO.readln();
        }

        return colorsWithDwarves;
    }

    private Optional<Dwarf> findDwarf(String inputName, Map<String, Map<String, Dwarf>> colorsWithDwarves) {

        return colorsWithDwarves.values().stream()
                .flatMap(colorMap -> colorMap.entrySet().stream())
                .filter(e -> e.getKey().equals(inputName))
                .map(Map.Entry::getValue)
                .findFirst();

    }
}