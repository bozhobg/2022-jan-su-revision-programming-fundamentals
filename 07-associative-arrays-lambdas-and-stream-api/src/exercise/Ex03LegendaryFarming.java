package exercise;

import java.util.LinkedHashMap;

class Ex03LegendaryFarming {

    void main() {
        final int neededMaterial = 250;

        LinkedHashMap<String, String> legendaryItems = new LinkedHashMap<>();
        legendaryItems.put("shards", "Shadowmourne");
        legendaryItems.put("fragments", "Valanyr");
        legendaryItems.put("motes", "Dragonwrath");

        LinkedHashMap<String, Integer> legendaryMaterials = new LinkedHashMap<>();
        legendaryItems.keySet().forEach(k -> legendaryMaterials.put(k, 0));

        LinkedHashMap<String, Integer> junkMaterials = new LinkedHashMap<>();

        String input = IO.readln();

        while (!input.isBlank()) {
            String[] split = input.split("\\s+");

            for (int p = 0; p < split.length / 2; p++) {
                String material = split[2 * p + 1].toLowerCase();
                int count = Integer.parseInt(split[2 * p]);

                if (!legendaryMaterials.containsKey(material)) {
                    junkMaterials.putIfAbsent(material, 0);
                    junkMaterials.put(material, junkMaterials.get(material) + count);
                } else {
                    legendaryMaterials.put(material, legendaryMaterials.get(material) + count);

                    if (legendaryMaterials.get(material) >= 250) {
                        IO.println("%s obtained!".formatted(legendaryItems.get(material)));
                        legendaryMaterials.put(material, legendaryMaterials.get(material) - neededMaterial);
                    }
                }
            }

            input = IO.readln();
        }

        legendaryMaterials.forEach((k, v) -> IO.println("%s: %d".formatted(k, v)));
        junkMaterials.forEach((k, v) -> IO.println("%s: %d".formatted(k, v)));

    }
}
