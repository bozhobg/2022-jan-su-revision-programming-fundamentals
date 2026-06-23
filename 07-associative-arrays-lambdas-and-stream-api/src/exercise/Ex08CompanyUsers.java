package exercise;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.stream.Collectors;

class Ex08CompanyUsers {

    void main() {
        LinkedHashMap<String, List<String>> companyUsers = new LinkedHashMap<>();
        String input = IO.readln();

        while (!"End".equals(input)) {
            String[] split = input.split("\\s->\\s");

            companyUsers.putIfAbsent(split[0], new ArrayList<>());
            if (!companyUsers.get(split[0]).contains(split[1])) companyUsers.get(split[0]).add(split[1]);

            input = IO.readln();
        }

        IO.readln(companyUsers.entrySet().stream()
                .map(e ->
                        "%s\n%s".formatted(
                                e.getKey(),
                                e.getValue().stream()
                                        .map(u -> "-- " + u)
                                        .collect(Collectors.joining("\n"))))
                .collect(Collectors.joining("\n")));
    }
}
