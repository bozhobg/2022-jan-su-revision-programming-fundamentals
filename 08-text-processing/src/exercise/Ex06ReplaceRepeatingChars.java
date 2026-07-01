package exercise;

class Ex06ReplaceRepeatingChars {

    void main() {
        StringBuilder input = new StringBuilder(IO.readln());
        int i = 0;

        do {
            char c = input.charAt(i);

            while (i + 1 < input.length() && input.charAt(i + 1) == c) {
                input.delete(i, i + 1);
            }

            i++;
        } while (i < input.length());

        IO.println(input);
    }
}
