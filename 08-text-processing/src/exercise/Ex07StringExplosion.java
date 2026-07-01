package exercise;

class Ex07StringExplosion {

    void main() {
        String input = IO.readln();

//        iterateAndAppendToResult(input);
        iterateAndEditInput(new StringBuilder(input));
    }

    private void iterateAndEditInput(StringBuilder input) {
        int skip = 0;

        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);

            if (c == '>') {
                skip += Integer.parseInt(input.substring(i + 1, i + 2));
            } else if (skip > 0) {
                input.delete(i, i + 1);
                skip--;
                i--;
            }
        }

        IO.println(input);
    }

    private void iterateAndAppendToResult(String input) {
        StringBuilder result = new StringBuilder();
        int skip = 0;

        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);

            if (c == '>') {
                skip += Integer.parseInt(input.substring(i + 1, i + 2));
            } else if (skip > 0) {
                skip--;
                continue;
            }

            result.append(c);
        }

        IO.println(result);
    }
}
