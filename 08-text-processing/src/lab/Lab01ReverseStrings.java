package lab;

class Lab01ReverseStrings {
    void main() {
        final String formatting = "%s = %s";
        String input = IO.readln();

        while(!"end".equals(input)) {
            IO.println(formatting.formatted(input, reverseString(input)));
            input = IO.readln();
        }
    }

    private String reverseString(String input) {
        StringBuilder sb = new StringBuilder();
        for (int c = input.length() - 1; c >=0; c--) sb.append(input.charAt(c));
        return sb.toString();
    }
}
