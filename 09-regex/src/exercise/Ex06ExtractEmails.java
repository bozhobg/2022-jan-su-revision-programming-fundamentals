package exercise;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

class Ex06ExtractEmails {

    void main() {
//        {user}@h{host}
        String regexEmail = "\\b(?<![._-])([A-Za-z0-9]+)([._-][A-Za-z0-9]+)*@[A-Za-z]+-?[A-Za-z]+(\\.[A-Za-z]+-?[A-Za-z]+)+\\b";
        Pattern patternEmail = Pattern.compile(regexEmail);
        Matcher matcherEmail = patternEmail.matcher(IO.readln());

        while (matcherEmail.find()) IO.println(matcherEmail.group());
    }
}
