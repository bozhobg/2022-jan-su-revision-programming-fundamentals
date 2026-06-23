package exercise;

import java.util.*;
import java.util.stream.Collectors;

class Ex09ForceBook {

    void main() {
        LinkedHashMap<String, List<String>> forceUsers = new LinkedHashMap<>();
        String input = IO.readln();

        while (!"Lumpawaroo".equals(input)) {

            if (input.contains("|")) {
//                    Darker | DCay
                String[] split = input.split("\\s\\|\\s");
                String inputUser = split[1];
                String inputForce = split[0];

                if (getUserForce(forceUsers, inputUser) == null) {
                    forceUsers.putIfAbsent(inputForce, new ArrayList<>());
                    forceUsers.get(inputForce).add(inputUser);
                }

            } else if (input.contains(" -> ")) {
//                    Ivan Ivanov -> Lighter
                String[] split = input.split(" -> ");
                String inputUser = split[0];
                String inputForce = split[1];

                String userFoundInForce = getUserForce(forceUsers, inputUser);

                if (userFoundInForce != null) forceUsers.get(userFoundInForce).remove(inputUser);

                forceUsers.putIfAbsent(inputForce, new ArrayList<>());
                forceUsers.get(inputForce).add(inputUser);

               IO.println("%s joins the %s side!".formatted(inputUser, inputForce));
            }

            input = IO.readln();
        }

        final String forceFormat = "Side: %s, Members: %d\n%s";
        final String userFormat = "! %s";


        IO.readln(forceUsers.entrySet().stream()
                .filter(e -> !e.getValue().isEmpty())
                .map(e -> forceFormat.formatted(
                        e.getKey(),
                        e.getValue().size(),
                        e.getValue().stream()
                                .map(userFormat::formatted)
                                .collect(Collectors.joining("\n"))))
                .collect(Collectors.joining("\n")));
    }

    private String getUserForce(LinkedHashMap<String, List<String>> forceUsers, String inputUser) {

        for (Map.Entry<String, List<String>> entry : forceUsers.entrySet()) {
            if (entry.getValue().contains(inputUser)) return entry.getKey();
        }

        return null;
    }

    private boolean isUserContained(LinkedHashMap<String, List<String>> forceUsers, String inputUser) {

        return forceUsers.values().stream()
                .flatMap(Collection::stream)
                .anyMatch(u -> u.equals(inputUser));
    }
}
