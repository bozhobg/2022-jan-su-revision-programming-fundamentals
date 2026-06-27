package more;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

class More03MOBAChallenger {

    void main() {
//        {player} -> {position} -> {skill}
//        <String> -> <String> -> <Integer>
//        {player} vs {player}

        printPlayersStatsForLoop(readData());
    }

    private void printPlayersStatsForLoop(HashMap<String, HashMap<String, Integer>> playersWithPositionsAndSkill) {
        LinkedHashMap<String, Integer> playerTotalSkill = new LinkedHashMap<>();
        List<String> players = new ArrayList<>();

        for (Map.Entry<String, HashMap<String, Integer>> player : playersWithPositionsAndSkill.entrySet()) {
            playerTotalSkill.putIfAbsent(player.getKey(), 0);
            playerTotalSkill.put(player.getKey(), calculateTotalScore(player.getValue()));

            if (!players.contains(player.getKey())) players.add(player.getKey());
        }

        Collections.sort(players,
                Comparator.comparing(playerTotalSkill::get, Comparator.reverseOrder())
                        .thenComparing(o -> (String) o));

        final String playerFormat = "%s: %d skill\n%s";
        String output = "";

        for (int p = 0; p < players.size(); p++) {
            String playerName = players.get(p);

            output += playerFormat.formatted(
                    playerName,
                    playerTotalSkill.get(playerName),
                    getPlayerPositionsSortedOutput(playersWithPositionsAndSkill.get(playerName))
            );

            if (p != players.size() - 1) output += "\n";
        }

        IO.println(output);
    }

    private String getPlayerPositionsSortedOutput(Map<String, Integer> positionSkill) {
        final String positionFormat = "- %s <::> %d";
        List<String> positions = new ArrayList<>();

        for (Map.Entry<String, Integer> entry : positionSkill.entrySet()) positions.add(entry.getKey());

        positions.sort(Comparator.comparing(positionSkill::get).reversed()
                .thenComparing(o -> (String) o));

        String output = "";

        for (int p = 0; p < positions.size(); p++) {
            String positionName = positions.get(p);
            output += positionFormat.formatted(positionName , positionSkill.get(positionName ));

            if (p != positions.size() - 1) output += "\n";
        }

        return output;

//        return positionSkill.entrySet().stream()
//                .sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue()))
//                .map(e -> positionFormat.formatted(e.getKey(), e.getValue()))
//                .collect(Collectors.joining("\n"));
    }

    private Integer calculateTotalScore(HashMap<String, Integer> positionSkill) {
        Integer totalScore = 0;

        for (Integer skill : positionSkill.values()) totalScore += skill;

        return totalScore;
    }

    private void printPlayersStatsStreamApi(HashMap<String, HashMap<String, Integer>> playersWithPositionsAndSkill) {
//        {player}: {totalSkill} skill
//        - {position} <::> {skill}
        final String playerFormat = "%s: %d skill\n%s";
        final String positionFormat = "- %s <::> %d";

        IO.println(
                playersWithPositionsAndSkill.entrySet().stream()
                        .sorted((u1, u2) -> {
                            Integer sum1 = u1.getValue().values().stream()
                                    .mapToInt(Integer::valueOf)
                                    .sum();
                            Integer sum2 = u2.getValue().values().stream()
                                    .mapToInt(Integer::valueOf)
                                    .sum();

                            if (sum1.compareTo(sum2) == 0) {
                                return u1.getKey().compareTo(u2.getKey());
                            }

                            return sum2.compareTo(sum1);
                        })
                        .map(e -> playerFormat.formatted(
                                e.getKey(),
                                e.getValue().values().stream().mapToInt(Integer::valueOf).sum(),
                                e.getValue().entrySet().stream()
                                        .sorted((p1, p2) -> {
                                            Integer skill1 = p1.getValue();
                                            Integer skill2 = p2.getValue();

                                            if (skill1.compareTo(skill2) == 0)
                                                return p1.getKey().compareTo(p2.getKey());

                                            return skill2.compareTo(skill1);
                                        })
                                        .map(position -> positionFormat
                                                .formatted(position.getKey(), position.getValue()))
                                        .collect(Collectors.joining("\n"))))
                        .collect(Collectors.joining("\n"))
        );
    }

    private HashMap<String, HashMap<String, Integer>> readData() {
        HashMap<String, HashMap<String, Integer>> playersWithPositionsAndSkill = new HashMap<>();
        String input = IO.readln();

        while (!"Season end".equals(input)) {
            if (input.contains("->")) readPlayerData(input, playersWithPositionsAndSkill);
            else if (input.contains(" vs ")) duelPlayers(input, playersWithPositionsAndSkill);

            input = IO.readln();
        }

        return playersWithPositionsAndSkill;
    }

    private void duelPlayers(String input, HashMap<String, HashMap<String, Integer>> playersWithPositionsAndSkill) {
        String[] players = input.split(" vs ");

        HashMap<String, Integer> playerAStats = playersWithPositionsAndSkill.get(players[0]);
        HashMap<String, Integer> playerBStats = playersWithPositionsAndSkill.get(players[1]);

        if (playerAStats == null || playerBStats == null) return;

        boolean isPositionCommon = playerAStats.keySet().stream().anyMatch(playerBStats::containsKey);

        if (!isPositionCommon) return;

        int player0TotalSkill = playerAStats.values().stream()
                .mapToInt(Integer::valueOf)
                .sum();
        int player1TotalSkill = playerBStats.values().stream()
                .mapToInt(Integer::valueOf)
                .sum();

        if (player0TotalSkill > player1TotalSkill) playersWithPositionsAndSkill.remove(players[1]);
        else if (player1TotalSkill > player0TotalSkill) playersWithPositionsAndSkill.remove(players[0]);
    }

    private void readPlayerData(String input, HashMap<String, HashMap<String, Integer>> playersWithPositionsAndSkill) {
        String[] data = input.split(" -> ");
        String inputPlayer = data[0];
        String inputPosition = data[1];
        Integer inputSkill = Integer.parseInt(data[2]);

        playersWithPositionsAndSkill.putIfAbsent(inputPlayer, new HashMap<>());
        HashMap<String, Integer> playerStats = playersWithPositionsAndSkill.get(inputPlayer);

        Integer currentSkill = playerStats.putIfAbsent(inputPosition, inputSkill);

        if (currentSkill != null && currentSkill < inputSkill) playerStats.put(inputPosition, inputSkill);
    }
}
