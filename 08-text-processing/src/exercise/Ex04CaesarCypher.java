package exercise;

class Ex04CaesarCypher {

    void main() {
        String input = IO.readln();
//        printCypherStringBuilder(input);
        printCypherString(input);
    }

    private void printCypherString(String input) {
        for (int c = 0; c < input.length(); c++) IO.print((char) (input.charAt(c) + 3));
    }

    private void printCypherStringBuilder(String input) {
        StringBuilder sb = new StringBuilder(input);
        for (int c = 0; c < sb.length(); c++) {
            char cyphered = (char) (sb.charAt(c) + 3);
            sb.setCharAt(c, cyphered);
        }
        IO.println(sb);
    }
}
