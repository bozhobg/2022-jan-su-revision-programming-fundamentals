package lab;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

class Lab01MatchFullName {

    void main() {
        String regex = "\\b[A-Z][a-z]+ [A-Z][a-z]+\\b";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(IO.readln());

        while (matcher.find()) {
            IO.print(matcher.group() + " ");
        }
    }
}
