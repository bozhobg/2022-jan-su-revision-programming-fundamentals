package more.ex04.teamwork.projects;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

class Ex04TeamworkProjects {

    void main() {
        List<Team> teams = readTeams(Integer.parseInt(IO.readln()));
        assignUsersToTeams(teams);

        List<Team> disbanded = getDisbandedTeams(teams);
        teams.removeAll(disbanded);

        IO.println(getTeamsOutput(teams));
        IO.println(getDisbandedOutput(disbanded));
    }

    private String getDisbandedOutput(List<Team> disbanded) {

        return "Teams to disband:\n" +
                disbanded.stream()
                        .map(Team::getName)
                        .collect(Collectors.joining("\n"));
    }

    private String getTeamsOutput(List<Team> teams) {

        return teams.stream()
                .sorted(Comparator.comparing(Team::getName))
                .map(t -> """
                        %s
                        - %s
                        %s""".formatted(
                        t.getName(),
                        t.getCreator().getUsername(),
                        t.getMembers().stream()
                                .map(m -> "-- %s".formatted(m.getUsername()))
                                .collect(Collectors.joining("\n"))))
                .collect(Collectors.joining("\n"));
    }

    private List<Team> getDisbandedTeams(List<Team> teams) {

        return teams.stream()
                .filter(t -> t.getMembers().isEmpty())
                .sorted(Comparator.comparing(Team::getName))
                .collect(Collectors.toList());
    }

    private void assignUsersToTeams(List<Team> teams) {
        String input = IO.readln();

        while (!"end of assignment".equals(input)) {
//            Petya->PowerPuffsCoders
            String[] data = input.split("->");
            String userInput = data[0];
            String teamInput = data[1];

            Team team = teams.stream().filter(t -> t.getName().equals(teamInput))
                    .findFirst()
                    .orElse(null);

            if (team == null) {
                IO.println("Team %s does not exist!".formatted(teamInput));
            } else if (isUserMember(userInput, teams)) {
                IO.println("Member %s cannot join team %s!".formatted(userInput, teamInput));
            } else {
                team.getMembers().add(new User(userInput));
            }

            input = IO.readln();
        }
    }

    private List<Team> readTeams(int teamsCount) {
        List<Team> teams = new ArrayList<>();

        for (int i = 0; i < teamsCount; i++) {
//            Didy-PowerPuffsCoders
            String[] data = IO.readln().split("-");
            String username = data[0];
            String teamName = data[1];


            if (teams.stream().anyMatch(t -> t.getName().equals(teamName))) {
                IO.println("Team %s was already created!".formatted(teamName));
                continue;
            } else if (isUserCreator(username, teams)) {
                IO.println("%s cannot create another team!".formatted(username));
                continue;
            }

            Team newTeam = new Team(teamName, new User(username));
            teams.add(newTeam);

            IO.println("Team %s has been created by %s!"
                    .formatted(newTeam.getName(), newTeam.getCreator().getUsername()));
        }

        return teams;
    }

    private boolean isUserCreator(String username, List<Team> teams) {
        return teams.stream().anyMatch(t -> t.getCreator().equals(username));
    }

    private boolean isUserMember(String userInput, List<Team> teams) {
        for (Team t : teams) {
            if (t.getCreator().getUsername().equals(userInput)) return true;

            for (User u : t.getMembers()) {
                if (u.getUsername().equals(userInput)) return true;
            }
        }

        return false;
    }
}
