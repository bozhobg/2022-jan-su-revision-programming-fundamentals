package more;

import java.util.*;

class More04SnowWhite {

    void main() {
//        {dwarfName} <:> {dwarfHatColor} <:> {dwarfPhysics}
//        <String> <:> <String> <:> <Integer>

        Map<String, Map<String, Integer>> hatColorsWithNamesAndPhysics = readData();
        printOutput(hatColorsWithNamesAndPhysics);
//        TODO: color counter or use classes
    }

    private void printOutput(Map<String, Map<String, Integer>> hatColorsWithNamesAndPhysics) {
//        order dwarves by physics in descending order and then by total count of dwarves wearing the same hat color
//        ({hatColor}) {name} <-> {physics}
        final String colorToDwarfFormat = "(%s) %s";

        hatColorsWithNamesAndPhysics.entrySet().stream()
                .flatMap(colorEntry -> colorEntry.getValue().entrySet().stream()
                        .map(dwarf -> new AbstractMap.SimpleEntry<String, Integer>(
                                colorToDwarfFormat.formatted(colorEntry.getKey(), dwarf.getKey()),
                                dwarf.getValue())))
                .sorted((cdp1, cdp2) -> {
                    if (cdp2.getValue().compareTo(cdp1.getValue()) == 0) {
                        return hatColorsWithNamesAndPhysics.get(parseColor(cdp2.getKey())).size()
                               - hatColorsWithNamesAndPhysics.get(parseColor(cdp1.getKey())).size();
                    }

                    return cdp2.getValue().compareTo(cdp1.getValue());
                })
                .map(cdp -> "%s <-> %d".formatted(cdp.getKey(), cdp.getValue()))
                .forEach(IO::println);
        ;
    }

    private String parseColor(String colorWithDwarfFormat) {
        String color = "";

        for (int c = 1; c < colorWithDwarfFormat.length(); c++) {
            if (colorWithDwarfFormat.charAt(c) == ')') break;
            color += colorWithDwarfFormat.charAt(c);
        }

        return color;
    }

    private Map<String, Map<String, Integer>> readData() {
        Map<String, Map<String, Integer>> hatColorsWithNamesAndPhysics = new LinkedHashMap<>();
        String input = IO.readln();

        while (!"Once upon a time".equals(input)) {
            String[] data = input.split(" <:> ");
            String inputName = data[0];
            String inputHatColor = data[1];
            Integer inputPhysics = Integer.valueOf(data[2]);

            hatColorsWithNamesAndPhysics.putIfAbsent(inputHatColor, new LinkedHashMap<>());

            Map<String, Integer> namesWithPhysicsForHatColor = hatColorsWithNamesAndPhysics.get(inputHatColor);
            Integer existingPhysicsForName = namesWithPhysicsForHatColor.get(inputName);

            if (existingPhysicsForName == null) namesWithPhysicsForHatColor.put(inputName, inputPhysics);
            else if (existingPhysicsForName < inputPhysics) namesWithPhysicsForHatColor.put(inputName, inputPhysics);

            input = IO.readln();
        }

        return hatColorsWithNamesAndPhysics;
    }
}
