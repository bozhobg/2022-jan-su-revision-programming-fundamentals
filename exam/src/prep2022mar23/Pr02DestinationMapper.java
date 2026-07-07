package prep2022mar23;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

class Pr02DestinationMapper {

    void main() {
        String regex = "([=/])([A-Z][A-Za-z]{2,})\\1";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(IO.readln());
        List<String> dests = new ArrayList<>();

        while (matcher.find()) {
            dests.add(matcher.group(2));
        }

        IO.println("Destinations: %s".formatted(dests.stream().collect(Collectors.joining(", "))));
        IO.println("Travel Points: %d".formatted(dests.stream().mapToInt(String::length).sum()));
    }
}
