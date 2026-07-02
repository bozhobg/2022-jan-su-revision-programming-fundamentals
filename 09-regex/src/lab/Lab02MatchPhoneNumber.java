package lab;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

class Lab02MatchPhoneNumber {

    void main() {
        String regex = "\\+359([ -])2\\1\\d{3}\\1\\d{4}\\b";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(IO.readln());
        List<String> results = new ArrayList<>();
        while (matcher.find()) results.add(matcher.group());
        IO.print(String.join(", ", results));
    }
}
