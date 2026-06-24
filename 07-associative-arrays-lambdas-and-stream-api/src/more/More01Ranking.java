package more;

import java.util.*;
import java.util.stream.Collectors;

class More01Ranking {

    void main() {
//        "{contest}:{password for contest}"
//        "end of contests"
//        "{contest}=>{password}=>{username}=>{points}"
//        "end of submissions"

        HashMap<String, String> contestPassword = readContestsWithPasswords();
        TreeMap<String, LinkedHashMap<String, Integer>> usersWithContestsPoints = readUsersWithContestPoints(contestPassword);
        printUserWithGreatestPoints(usersWithContestsPoints);
        printUsersWithContestsPoints(usersWithContestsPoints);
    }

    private void printUsersWithContestsPoints(TreeMap<String, LinkedHashMap<String, Integer>> usersWithContestsPoints) {
        final String userFormat = "%s\n%s";
        final String contestFormat = "#  %s -> %d";

        IO.println("Ranking: ");
        IO.println(
                usersWithContestsPoints.entrySet().stream()
                        .map(u -> userFormat.formatted(
                                u.getKey(),
                                u.getValue().entrySet().stream()
                                        .sorted((c1, c2)
                                                -> c2.getValue().compareTo(c1.getValue()))
                                        .map(c -> contestFormat.formatted(c.getKey(), c.getValue()))
                                        .collect(Collectors.joining("\n"))
                        ))
                        .collect(Collectors.joining("\n"))
        );
    }

    private void printUserWithGreatestPoints(TreeMap<String, LinkedHashMap<String, Integer>> usersWithContestsPoints) {
        AbstractMap.SimpleEntry<String, Integer> maxPointsUser = usersWithContestsPoints.entrySet().stream()
                .map(e -> new AbstractMap.SimpleEntry<String, Integer>(
                        e.getKey(), e.getValue().values().stream().mapToInt(Integer::valueOf).sum()))
                .max(Comparator.comparingInt(AbstractMap.SimpleEntry::getValue))
                .orElseThrow(NoSuchElementException::new);

        IO.println("Best candidate is %s with total %d points."
                .formatted(maxPointsUser.getKey(), maxPointsUser.getValue()));
    }

    private TreeMap<String, LinkedHashMap<String, Integer>> readUsersWithContestPoints(HashMap<String, String> contestPassword) {
        String input = IO.readln();
        TreeMap<String, LinkedHashMap<String, Integer>> usersWithContestsPoints = new TreeMap<>();

        while (!"end of submissions".equals(input)) {
            String[] data = input.split("=>");
            String inputContest = data[0];
            String inputPassword = data[1];
            String inputUsername = data[2];
            Integer inputPoints = Integer.parseInt(data[3]);

            if (areContestAndPasswordValid(contestPassword, inputContest, inputPassword)) {
                usersWithContestsPoints.putIfAbsent(inputUsername, new LinkedHashMap<>());
                LinkedHashMap<String, Integer> userContestPoints = usersWithContestsPoints.get(inputUsername);

                userContestPoints.putIfAbsent(inputContest, 0);
                if (userContestPoints.get(inputContest) < inputPoints) userContestPoints.put(inputContest, inputPoints);
            }

            input = IO.readln();
        }

        return usersWithContestsPoints;
    }

    private boolean areContestAndPasswordValid(
            HashMap<String, String> contestPassword, String inputContest, String inputPassword
    ) {
        return contestPassword.get(inputContest) != null && contestPassword.get(inputContest).equals(inputPassword);
    }

    private HashMap<String, String> readContestsWithPasswords() {
        HashMap<String, String> contestPassword = new HashMap<>();
        String input = IO.readln();

        while (!"end of contests".equals(input)) {
            String[] data = input.split(":");

            contestPassword.putIfAbsent(data[0], null);
            contestPassword.put(data[0], data[1]);

            input = IO.readln();
        }

        return contestPassword;
    }
}
