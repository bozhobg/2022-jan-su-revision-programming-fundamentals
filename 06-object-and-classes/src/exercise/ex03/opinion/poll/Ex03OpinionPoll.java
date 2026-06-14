package exercise.ex03.opinion.poll;

import java.util.ArrayList;
import java.util.List;

class Ex03OpinionPoll {
    void main() {
        List<Person> people = readPeople(Integer.parseInt(IO.readln()));

        people.stream()
                .filter(p -> p.getAge() > 30)
                .forEach(IO::println);
    }

    private List<Person> readPeople(int n) {
        List<Person> people = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String[] input = IO.readln().split(" ");
            people.add(new Person(input[0], Integer.parseInt(input[1])));
        }

        return people;
    }
}
