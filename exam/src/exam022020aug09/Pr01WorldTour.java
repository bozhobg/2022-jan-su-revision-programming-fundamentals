package exam022020aug09;

class Pr01WorldTour {

    void main() {
        StringBuilder dests = new StringBuilder(IO.readln());
        String input = IO.readln();

        while (!"Travel".equals(input)) {
            String[] split = input.split(":");
            String command = split[0];

            switch (command) {
                case "Add Stop":
//                    Add Stop:{index}:{string}
                    addStop(dests, Integer.parseInt(split[1]), split[2]);
                    IO.println(dests);
                    break;
                case "Remove Stop":
//                    Remove Stop:{start_index}:{end_index}
                    removeStop(dests, Integer.parseInt(split[1]), Integer.parseInt(split[2]));
                    IO.println(dests);
                    break;
                case "Switch":
//                    Switch:{old_string}:{new_string}
                    dests = getWithReplacedSubstring(dests, split[1], split[2]);
                    IO.println(dests);
                    break;
            }

            input = IO.readln();
        }

        IO.println("Ready for world tour! Planned stops: %s".formatted(dests));
    }

    private StringBuilder getWithReplacedSubstring(StringBuilder dests, String oldString, String newString) {
        return new StringBuilder(dests.toString().replaceAll(oldString, newString));
    }

    private void removeStop(StringBuilder dests, int startIndex, int endIndex) {
        if (isIndexNotValid(startIndex, dests) || isIndexNotValid(endIndex, dests)) return;
        dests.delete(Math.min(startIndex, endIndex), Math.max(startIndex, endIndex) + 1);
    }

    private void addStop(StringBuilder dests, int index, String string) {
        if (isIndexNotValid(index, dests)) return;
        dests.insert(index, string);
    }

    private boolean isIndexNotValid(int index, StringBuilder string) {
        return index < 0 || string.length() <= index;
    }
}
