package more;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

class More04SantasSecretHelper {

    private class Kid {
        private String name;
        private char behaviour;

        public Kid(String name, char behaviour) {
            this.name = name;
            this.behaviour = behaviour;
        }

        public String getName() {
            return name;
        }

        public char getBehaviour() {
            return behaviour;
        }
    }

    void main() {
        int key = Integer.parseInt(IO.readln());
        String input = IO.readln();
        Map<String, Character> kidsBehaviour = new LinkedHashMap<>();

        while (!"end".equals(input)) {
            String decrypted = decryptInput(key, input);
            Kid kid = extractData(decrypted);
            if (kid != null) kidsBehaviour.put(kid.getName(), kid.getBehaviour());

            input = IO.readln();
        }

        kidsBehaviour.entrySet().stream()
                .filter(e -> e.getValue() == 'G')
                .forEach(k -> IO.println(k.getKey()));
    }

    private Kid extractData(String decrypted) {
        String regex = "@([A-Za-z]+)[^@!:>-]*!([GN])!";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(decrypted);
        if (!matcher.find()) return null;

        return new Kid(matcher.group(1), matcher.group(2).charAt(0));
    }

    private String decryptInput(int key, String input) {
        StringBuilder sb = new StringBuilder();
        for (char c : input.toCharArray()) sb.append((char) ((int) c - key));

        return sb.toString();
    }
}
