package final20220403;

import java.util.LinkedHashMap;
import java.util.Map;

class Pr03Followers {
    private class User {
        private String username;
        private int likes;
        private int comments;

        private User(String username) {
            this.username = username;
        }

        private void addLikes(int likes) {
            this.likes += likes;
        }

        private void increaseComments() {
            this.comments++;
        }

        private String getFormatted() {
            return "%s: %d".formatted(this.username, this.likes + this.comments);
        }
    }

    void main() {
        String input = IO.readln();
        Map<String, User> mapUsers = new LinkedHashMap<>();

        while (!"Log out".equals(input)) {
            String[] split = input.split(": ");
            String command = split[0];
            String username = split[1];

            switch (command) {
                case "New follower":
                    mapUsers.putIfAbsent(username, new User(username));
                    break;
                case "Like":
                    mapUsers.putIfAbsent(username, new User(username));
                    mapUsers.get(username).addLikes(Integer.parseInt(split[2]));
                    break;
                case "Comment":
                    mapUsers.putIfAbsent(username, new User(username));
                    mapUsers.get(username).increaseComments();
                    break;
                case "Blocked":
                    if (mapUsers.remove(username) == null) IO.println("%s doesn't exist.".formatted(username));
                    break;
            }

            input = IO.readln();
        }

        IO.println("%d followers".formatted(mapUsers.size()));
        mapUsers.values().forEach(u -> IO.println(u.getFormatted()));
    }
}
