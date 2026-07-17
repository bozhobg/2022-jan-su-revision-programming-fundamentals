package final20220403;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

class Pr02EncryptingPasswords {

    void main() {
        int lines = Integer.parseInt(IO.readln());
        String regex = "(?<encl>.+)\\>(?<pass>(?<digits>\\d{3})\\|(?<lower>[a-z]{3})\\|(?<upper>[A-Z]{3})\\|(?<symbols>[^<>]{3}))\\<\\k<encl>";
        Pattern pattern = Pattern.compile(regex);
        for (int l = 0; l < lines; l++) {
            Matcher matcher = pattern.matcher(IO.readln());
            if (matcher.find()) IO.println(
                    "Password: %s%s%s%s".formatted(
                            matcher.group("digits"),
                            matcher.group("lower"),
                            matcher.group("upper"),
                            matcher.group("symbols")
                    ));
            else IO.println("Try another password!");
        }
    }
}
