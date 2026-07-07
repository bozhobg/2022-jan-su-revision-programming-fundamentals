package prep2022mar23;

import java.util.*;
import java.util.stream.Collectors;

class Pr03HeroesOfCodeAndLogicIV {

    final static int MAX_HP = 100;
    final static int MAX_MP = 200;

    private class Hero {
        private String name;
        private int hp;
        private int mp;

        private Hero(String name, int hp, int mp) {
            this.name = name;
            this.setHp(hp);
            this.setMp(mp);
        }

        String getName() {
            return this.name;
        }

        int getHp() {
            return this.hp;
        }

        int getMp() {
            return this.mp;
        }

        public void setHp(int hp) {
            this.hp = Math.min(hp, MAX_HP);
        }

        public void setMp(int mp) {
            this.mp = Math.min(mp, MAX_MP);
        }
    }

    void main() {
        Map<String, Hero> heroes = readHeroes();
        String input = IO.readln();

        while (!"End".equals(input)) {
            String[] action = input.split(" - ");
            String command = action[0];
            String heroName = action[1];
            Hero hero = heroes.get(heroName);

            if (hero != null) switch (command) {
                case "CastSpell":
//                    "CastSpell – {hero name} – {MP needed} – {spell name}"
                    castSpell(hero, Integer.parseInt(action[2]), action[3]);
                    break;
                case "TakeDamage":
//                   "TakeDamage – {hero name} – {damage} – {attacker}"
                    takeDamage(heroes, hero, Integer.parseInt(action[2]), action[3]);
                    break;
                case "Recharge":
//                   "Recharge – {hero name} – {amount}"
                    recharge(hero, Integer.parseInt(action[2]));
                    break;
                case "Heal":
//                    "Heal – {hero name} – {amount}"
                    heal(hero, Integer.parseInt(action[2]));
                    break;
            }

            input = IO.readln();
        }

        String heroOutput = "%s\n  HP: %d\n  MP: %d";
        IO.println(heroes.values().stream()
                .map(h -> heroOutput.formatted(h.getName(), h.getHp(), h.getMp()))
                .collect(Collectors.joining(System.lineSeparator())));
    }

    private void heal(Hero hero, int heal) {
        int oldHp = hero.getHp();
        hero.setHp(oldHp + heal);
        IO.println("%s healed for %d HP!"
                .formatted(hero.getName(), hero.getHp() - oldHp));
    }

    private void recharge(Hero hero, int recharge) {
        int oldMp = hero.getMp();
        hero.setMp(oldMp + recharge);
        IO.println("%s recharged for %d MP!"
                .formatted(hero.getName(), hero.getMp() - oldMp));
    }

    private void takeDamage(Map<String, Hero> heroes, Hero hero, int damage, String attacker) {
        if (damage < hero.getHp()) {
            hero.setHp(hero.getHp() - damage);
            IO.println("%s was hit for %d HP by %s and now has %d HP left!"
                    .formatted(hero.getName(), damage, attacker, hero.getHp()));
        } else {
            heroes.remove(hero.getName());
            IO.println("%s has been killed by %s!"
                    .formatted(hero.getName(), attacker));
        }
    }

    private void castSpell(Hero hero, int neededMp, String spellName) {
        if (neededMp <= hero.getMp()) {
            hero.setMp(hero.getMp() - neededMp);
            IO.println("%s has successfully cast %s and now has %d MP!"
                    .formatted(hero.getName(), spellName, hero.getMp()));
        } else {
            IO.println("%s does not have enough MP to cast %s!"
                    .formatted(hero.getName(), spellName));
        }
    }

    private Map<String, Hero> readHeroes() {
        Map<String, Hero> heroes = new LinkedHashMap<>();
        int count = Integer.parseInt(IO.readln());
        for (int h = 0; h < count; h++) {
            String[] data = IO.readln().split("\\s+");
            heroes.put(data[0], new Hero(data[0], Integer.parseInt(data[1]), Integer.parseInt(data[2])));
        }
        return heroes;
    }
}
