package prep2022mar25;

class Pr01PasswordReset {

    void main() {
        StringBuilder message = new StringBuilder(IO.readln());
        String input = IO.readln();

        while (!"Reveal".equals(input)) {
            String[] instruction = input.split(":\\|:");
            String command = instruction[0];

            switch (command) {
                case "InsertSpace":
//                    "InsertSpace:|:{index}"
                    insertSpace(message, Integer.parseInt(instruction[1]));
                    break;
                case "Reverse":
//                        "Reverse:|:{substring}":
                    reverseSubstringAndAppend(message, instruction[1]);
                    break;
                case "ChangeAll":
//                    "ChangeAll:|:{substring}:|:{replacement}"
                    message = changeAll(message, instruction[1], instruction[2]);
                    break;
            }

            input = IO.readln();
        }

        IO.println("You have a new text message: %s".formatted(message));
    }

    private StringBuilder changeAll(StringBuilder message, String substring, String replacement) {
        return new StringBuilder(message.toString().replaceAll(substring, replacement));
    }

    private void reverseSubstringAndAppend(StringBuilder message, String substring) {
        int startIndex = message.indexOf(substring);
        if (startIndex == -1) {
            IO.println("error");
            return;
        }
        int endIndex = startIndex + substring.length();
        message.delete(startIndex, endIndex);
        message.append(new StringBuilder(substring).reverse());
    }

    private void insertSpace(StringBuilder message, int index) {
        message.insert(index, " ");
    }
}
