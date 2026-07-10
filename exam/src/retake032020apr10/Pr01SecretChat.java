package retake032020apr10;

class Pr01SecretChat {

    void main() {
        StringBuilder message = new StringBuilder(IO.readln());
        String input = IO.readln();

        while (!"Reveal".equals(input)) {
            String[] split = input.split(":\\|:");
            String command = split[0];

            switch (command) {
                case "InsertSpace":
//                    "InsertSpace:|:{index}"
                    insertSpace(message, Integer.parseInt(split[1]));
                    break;

                case "Reverse":
//                    "Reverse:|:{substring}"
                    appendReversedSubstringIfContained(message, split[1]);
                    break;

                case "ChangeAll":
//                    "ChangeAll:|:{substring}:|:{replacement}"
                    message = changeAllOccurrences(message, split[1], split[2]);
            }

            input = IO.readln();
        }

        IO.println("You have a new text message: %s".formatted(message));
    }

    private StringBuilder changeAllOccurrences(StringBuilder message, String substring, String replacement) {
        return new StringBuilder(message.toString().replaceAll(substring, replacement));
    }

    private void appendReversedSubstringIfContained(StringBuilder message, String substring) {
        int index = message.indexOf(substring);

        if (index == -1) {
            IO.println("error");
            return;
        }

        message.delete(index, index + substring.length());
        message.append(new StringBuilder(substring).reverse());
    }

    private void insertSpace(StringBuilder message, int index) {
        message.insert(index, " ");
    }
}
