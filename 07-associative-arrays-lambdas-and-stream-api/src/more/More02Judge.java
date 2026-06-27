package more;

import java.util.*;
import java.util.stream.Collectors;

class More02Judge {

    void main() {
//        "{username} -> {contest} -> {points}" - <String> -> <String> -> <Integer>

//        LinkedHashMap<String, LinkedHashMap<String, Integer>> usersWithContestsPoints = new LinkedHashMap<>();
        LinkedHashMap<String, LinkedHashMap<String, Integer>> contestsWithUserPoints = readData();
        printContestsRanking(contestsWithUserPoints);
        printIndividualStandings(contestsWithUserPoints);
    }

    private void printIndividualStandings(LinkedHashMap<String, LinkedHashMap<String, Integer>> contestsWithUserPoints) {

        final String standingsFormat = "%s -> %d";

        LinkedHashMap<String, Integer> userTotalPointsStandings = contestsWithUserPoints.values().stream()
                .map(LinkedHashMap::entrySet)
                .flatMap(el ->
                        el.stream().map(AbstractMap.SimpleEntry::new))
                .collect(Collectors.toMap(
                        AbstractMap.SimpleEntry::getKey,
                        AbstractMap.SimpleEntry::getValue,
                        Integer::sum,
                        LinkedHashMap::new));

        IO.println("Individual standings:");
        IO.println(getStandingsFormatted(userTotalPointsStandings, standingsFormat));
    }

    private void printContestsRanking(LinkedHashMap<String, LinkedHashMap<String, Integer>> contestsWithUserPoints) {
//        {constestName}: {participants.Count} participants

        final String contestFormat = "%s: %d participants\n%s";
        final String contestUserFormat = "%s <::> %d";

        IO.println(contestsWithUserPoints.entrySet().stream()
                .map(e -> contestFormat.formatted(
                        e.getKey(), e.getValue().size(), getStandingsFormatted(e.getValue(), contestUserFormat)))
                .collect(Collectors.joining("\n")));
    }

    private String getStandingsFormatted(LinkedHashMap<String, Integer> usersPointsForContest, String format) {
//        {position}. {username} <::> {points}

        List<String> outputAsList = usersPointsForContest.entrySet().stream()
                .sorted((e1, e2) -> {
                    if (e2.getValue().compareTo(e1.getValue()) == 0) return e1.getKey().compareTo(e2.getKey());

                    return e2.getValue().compareTo(e1.getValue());
                })
                .map(e -> format.formatted(e.getKey(), e.getValue()))
                .collect(Collectors.toList());

        addRankToUserPointsOutputList(outputAsList);

        return String.join("\n", outputAsList);
    }

    private void addRankToUserPointsOutputList(List<String> outputAsList) {
        String rankFormat = "%d. %s";

        for (int i = 0; i < outputAsList.size(); i++) {
            outputAsList.set(i, rankFormat.formatted(i + 1, outputAsList.get(i)));
        }
    }

    private LinkedHashMap<String, LinkedHashMap<String, Integer>> readData() {

        LinkedHashMap<String, LinkedHashMap<String, Integer>> contestsWithUserPoints = new LinkedHashMap<>();
        String input = IO.readln();

        while (!"no more time".equals(input)) {
            String[] data = input.split(" -> ");
            String inputUsername = data[0];
            String inputContest = data[1];
            Integer inputPoints = Integer.parseInt(data[2]);

            contestsWithUserPoints.putIfAbsent(inputContest, new LinkedHashMap<>());
            LinkedHashMap<String, Integer> contest = contestsWithUserPoints.get(inputContest);
            contest.putIfAbsent(inputUsername, 0);
            Integer userPoints = contest.get(inputUsername);

            if (userPoints <= inputPoints) contest.put(inputUsername, inputPoints);

            input = IO.readln();
        }


        return contestsWithUserPoints;
    }
}
