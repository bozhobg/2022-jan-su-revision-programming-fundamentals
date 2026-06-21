package exercise;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Ex06Courses {

    void main() {
        final String courseFormat = "%s: %d\n%s";
        final String studentFormat = "-- %s";

        LinkedHashMap<String, List<String>> mapCourseStudents = new LinkedHashMap<>();
        String input = IO.readln();

        while (!"end".equals(input)) {
            String[] data = input.split(" : ");
            mapCourseStudents.putIfAbsent(data[0], new ArrayList<>());
            mapCourseStudents.get(data[0]).add(data[1]);
//            TODO: validate if student exists

            input = IO.readln();
        }

        mapCourseStudents.entrySet().stream()
                .map(e -> courseFormat.formatted(
                        e.getKey(),
                        e.getValue().size(),
                        e.getValue().stream()
                                .map(s -> studentFormat.formatted(s))
                                .collect(Collectors.joining("\n"))))
                .forEach(IO::println);
    }
}
