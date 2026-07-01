package more;

class More04MorseCodeTranslator {

    void main() {
        String[] morse = IO.readln().split("\\s+");
        StringBuilder result = new StringBuilder();
        for (String s : morse)  result.append(parseChar(s));
        IO.println(result);
    }

    char parseChar(String code) throws IllegalArgumentException {
        return switch (code) {
            case ".-" -> 'A';
            case "-..." -> 'B';
            case "-.-." -> 'C';
            case "-.." -> 'D';
            case "." -> 'E';
            case "..-." -> 'F';
            case "--." -> 'G';
            case "...." -> 'H';
            case ".." -> 'I';
            case ".---" -> 'J';
            case "-.-" -> 'K';
            case ".-.." -> 'L';
            case "--" -> 'M';
            case "-." -> 'N';
            case "---" -> 'O';
            case ".--." -> 'P';
            case "--.-" -> 'Q';
            case ".-." -> 'R';
            case "..." -> 'S';
            case "-" -> 'T';
            case "..-" -> 'U';
            case "...-" -> 'V';
            case ".--" -> 'W';
            case "-..-" -> 'X';
            case "-.--" -> 'Y';
            case "--.." -> 'Z';
            case "|" -> ' ';
            default -> throw new IllegalArgumentException();
        };
    }
}
