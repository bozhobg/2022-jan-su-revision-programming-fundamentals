package lab;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

class Lab03MatchDates {

    void main() {
//        dd{separator}MMM{separator}yyyy
        final String outputFormat = "Day: %s, Month: %s, Year: %s";
        final String groupDay = "day";
        final String groupMonth = "month";
        final String groupYear = "year";
        final String regex = "\\b(?<%s>\\d{2})(?<sep>[./-])(?<%s>[A-Z][a-z]{2})\\k<sep>(?<%s>\\d{4})\\b"
                .formatted(groupDay, groupMonth, groupYear);

        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(IO.readln());

        while (matcher.find()) IO.println(outputFormat.formatted(
                matcher.group(groupDay),
                matcher.group(groupMonth),
                matcher.group(groupYear))
        );

    }
}
