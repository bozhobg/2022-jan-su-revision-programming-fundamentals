package prep2022mar23;

class Pr01ImitationGame {

    void main() {
        StringBuilder encrypted = new StringBuilder(IO.readln());
        String input = IO.readln();

        while (!"Decode".equals(input)) {
            String[] split = input.split("\\|");

            switch (split[0]) {
                case "Move":
                    moveFirstLetters(encrypted, Integer.parseInt(split[1]));
                    break;
                case "Insert":
                    insertValueBeforeIndex(encrypted, Integer.parseInt(split[1]), split[2]);
                    break;
                case "ChangeAll":
                    encrypted = changeAll(encrypted, split[1], split[2]);
                    break;
            }

//            IO.println(encrypted);
            input = IO.readln();
        }

        IO.println("The decrypted message is: %s".formatted(encrypted));
    }

    private StringBuilder changeAll(StringBuilder encrypted, String substring, String replace) {
        return new StringBuilder(encrypted.toString().replaceAll(substring, replace));
    }

    private void insertValueBeforeIndex(StringBuilder encrypted, int index, String value) {
        if (index >= encrypted.length()) encrypted.append(value);
        else if (index < 0) encrypted.insert(0, value);
        else encrypted.insert(index, value);
    }

    private void moveFirstLetters(StringBuilder encrypted, int n) {
        String firstLetters = encrypted.substring(0, n);
        encrypted.delete(0, n).append(firstLetters);
    }
}
