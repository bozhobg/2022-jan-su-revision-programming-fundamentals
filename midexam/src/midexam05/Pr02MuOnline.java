void main() {
    int health = 100;
    int bitcoins = 0;
    String[] rooms = IO.readln().split("\\|");

    for (int r = 0; r < rooms.length; r++) {
        String[] command = rooms[r].split(" ");

        switch (command[0]) {
            case "potion":
                health = heal(health, Integer.parseInt(command[1]));
                break;

            case "chest":
                int foundBitcoins = Integer.parseInt(command[1]);
                bitcoins += foundBitcoins;
                IO.println("You found %d bitcoins.".formatted(foundBitcoins));
                break;

            default:
                String monster = command[0];
                int attack = Integer.parseInt(command[1]);
                health -= attack;
                if (health > 0) {
                    IO.println("You slayed %s.".formatted(monster));
                } else {
                    IO.println("You died! Killed by %s.\nBest room: %d".formatted(monster, r + 1));
                    return;
                }
        }
    }

//    "You've made it!"
//    "Bitcoins: {bitcoins}"
//    "Health: {health}"

    IO.println(String.format(
                    """
                    You've made it!
                    Bitcoins: %d
                    Health: %d""", bitcoins, health ));
}

private int heal(int health, int potion) {
    int newHealth = health + potion;
    if (newHealth > 100) newHealth = 100;

    IO.println("You healed for %d hp.".formatted(newHealth - health));
    IO.println("Current health: %d hp.".formatted(newHealth));

    return newHealth;
}