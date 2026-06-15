package exercise.ex07.order.by.age;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

class Ex07OrderByAge {

    void main() {

        List<Person> people = readPeople();
        people.stream()
                .sorted((p1, p2) -> Integer.compare(p1.getAge(), p2.getAge()))
                .forEach(IO::println);
    }

    private List<Person> readPeople() {
        List<Person> people = new ArrayList<>();
        String input = IO.readln();

        while (!"End".equals(input)) {
            String[] split = input.split("\\s+");
            people.add(new Person(split[0], split[1], Integer.parseInt(split[2])));

            input = IO.readln();
        }

        return people;
    }
}
