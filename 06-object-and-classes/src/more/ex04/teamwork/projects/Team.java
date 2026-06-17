package more.ex04.teamwork.projects;

import java.util.ArrayList;
import java.util.List;

class Team {
    private String name;
    private User creator;
    private List<User> members;

    Team(String name, User creator) {
        this.name = name;
        this.creator = creator;
        this.members = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public User getCreator() {
        return creator;
    }

    public List<User> getMembers() {
        return members;
    }
}
