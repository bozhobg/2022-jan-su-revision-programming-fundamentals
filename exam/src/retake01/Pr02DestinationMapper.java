package retake01;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

class Pr02DestinationMapper {

    void main() {
        List<String> locations = new ArrayList<>();

        String regex = "([=/])(?<location>[A-Z][A-Za-z]{2,})\\1";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(IO.readln());

        while (matcher.find()) locations.add(matcher.group("location"));

        IO.println("Destinations: %s".formatted(String.join(", ", locations)));
        IO.println("Travel points: %d".formatted(locations.stream().mapToInt(String::length).sum()));
    }
}
