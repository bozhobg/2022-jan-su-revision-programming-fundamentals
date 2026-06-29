package more;

import java.util.*;
import java.util.stream.Collectors;

class More05DragonArmy {

    class Dragon {
        private String name;
        private String type;
        //        stats
        private int damage;
        private int health;
        private int armor;

        Dragon(String name, String type, String damage, String health, String armor) {
            this.name = name;
            this.type = type;
            this.setDamage(damage);
            this.setHealth(health);
            this.setArmor(armor);
        }

        String getName() {
            return this.name;
        }

        String getType() {
            return this.type;
        }

        int getDamage() {
            return this.damage;
        }

        void setDamage(String damage) {
            if ("null".equals(damage)) this.damage = 45;
            else this.damage = Integer.parseInt(damage);
        }

        int getHealth() {
            return this.health;
        }

        void setHealth(String health) {
            if ("null".equals(health)) this.health = 250;
            else this.health = Integer.parseInt(health);
        }

        int getArmor() {
            return this.armor;
        }

        void setArmor(String armor) {
            if ("null".equals(armor)) this.armor = 10;
            else this.armor = Integer.parseInt(armor);
        }

        @Override
        public boolean equals(Object o) {
            if (o == null || getClass() != o.getClass()) return false;
            Dragon dragon = (Dragon) o;
            return Objects.equals(name, dragon.name) && Objects.equals(type, dragon.type);
        }

        @Override
        public int hashCode() {
            return Objects.hash(name, type);
        }


        @Override
        public String toString() {
//            -{Name} -> damage: {damage}, health: {health}, armor: {armor}

            return "-%s -> damage: %d, health: %d, armor: %d".formatted(
                    this.getName(), this.getDamage(), this.getHealth(), this.getArmor()
            );
        }
    }

    class TypeAverages {
        private String type;
        private double averageDamage;
        private double averageHealth;
        private double averageArmor;

        TypeAverages(String type, List<Dragon> dragons) {
            this.type = type;

            double totalDamage = 0d;
            double totalHealth = 0d;
            double totalArmor = 0d;

            for (Dragon d : dragons) {
                totalDamage += d.getDamage();
                totalHealth += d.getHealth();
                totalArmor += d.getArmor();
            }

            int dragonsCount = dragons.size();
            this.averageDamage = totalDamage / dragonsCount;
            this.averageHealth = totalHealth / dragonsCount;
            this.averageArmor = totalArmor / dragonsCount;
        }

        String getType() {
            return this.type;
        }

        double getAverageDamage() {
            return this.averageDamage;
        }

        double getAverageHealth() {
            return this.averageHealth;
        }

        double getAverageArmor() {
            return this.averageArmor;
        }
    }

    void main() {
        printData(readData(Integer.parseInt(IO.readln())));
    }

    private void printData(Map<String, List<Dragon>> mapTypeDragon) {
//        {Type}::({damage}/{health}/{armor})
        final String typeOverallFormat = "%s::(%.2f/%.2f/%.2f)\n%s";
//        "-{Name} -> damage: {damage}, health: {health}, armor: {armor}"
        final String dragonStatsFormat = "-%s -> damage: %d, health: %d, armor: %d";

        IO.println(
                mapTypeDragon.entrySet().stream()
                        .map(e -> {
                            TypeAverages typeAverages = new TypeAverages(e.getKey(), e.getValue());

                            return typeOverallFormat.formatted(
                                    typeAverages.getType(),
                                    typeAverages.getAverageDamage(),
                                    typeAverages.getAverageHealth(),
                                    typeAverages.getAverageArmor(),
                                    e.getValue().stream()
                                            .sorted(Comparator.comparing(Dragon::getName))
                                            .map(d -> dragonStatsFormat.formatted(
                                                    d.getName(), d.getDamage(), d.getHealth(), d.getArmor()))
                                            .collect(Collectors.joining("\n")));
                        })
                        .collect(Collectors.joining("\n"))
        );
    }

    private Map<String, List<Dragon>> readData(int inputLines) {
        Map<String, List<Dragon>> mapTypeDragons = new LinkedHashMap<>();

        for (int l = 0; l < inputLines; l++) {
//            {type} {name} {damage} {health} {armor}
            String[] data = IO.readln().split(" ");

            String inputType = data[0];
            String inputName = data[1];
            String inputDamage = data[2];
            String inputHealth = data[3];
            String inputArmor = data[4];

            Dragon inputDragon = new Dragon(inputName, inputType, inputDamage, inputHealth, inputArmor);

            mapTypeDragons.putIfAbsent(inputType, new ArrayList<>());

            List<Dragon> typeDragons = mapTypeDragons.get(inputType);
            int index = typeDragons.indexOf(inputDragon);

            if (index == -1) typeDragons.add(inputDragon);
            else typeDragons.set(index, inputDragon);
        }

        return mapTypeDragons;
    }
}
