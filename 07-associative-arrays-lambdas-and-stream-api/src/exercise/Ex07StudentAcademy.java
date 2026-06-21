package exercise;

import java.util.*;
import java.util.stream.Collectors;

import static java.util.Map.entry;

class Ex07StudentAcademy {
    static final String FORMAT_NEW_LINE = "%s -> %.2f\n";
    static final String FORMAT_NO_LINE = "%s -> %.2f";

    void main() {

        LinkedHashMap<String, List<Double>> mapStudentGrades = new LinkedHashMap<>();
        int lines = Integer.parseInt(IO.readln());

        for (int l = 0; l < lines; l++) {
            String student = IO.readln();
            double grade = Double.parseDouble(IO.readln());

            mapStudentGrades.putIfAbsent(student, new ArrayList<>());
            mapStudentGrades.get(student).add(grade);
        }

//        printAboveAverageWithLoop(mapStudentGrades);
        printAboveAverageWithStreamReduce(mapStudentGrades);
    }

    private void printAboveAverageWithStreamReduce(LinkedHashMap<String, List<Double>> mapStudentGrades) {

        LinkedHashMap<String, Double> mapStudentAvgGrade = mapStudentGrades.entrySet().stream()
                .map(entry -> {
                    double avg = entry.getValue().stream()
                            .mapToDouble(Double::valueOf)
                            .average()
                            .orElse(0.0);

                    return new AbstractMap.SimpleEntry<>(entry.getKey(), avg);
                })
                .filter(newEntry -> 4.50 <= newEntry.getValue())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (oldKey, newKey) -> newKey,
                        LinkedHashMap::new));

        IO.print(mapStudentAvgGrade.entrySet().stream()
                .map(e -> FORMAT_NO_LINE.formatted(e.getKey(), e.getValue()))
                .collect(Collectors.joining("\n")));
    }

    private void printAboveAverageWithLoop(LinkedHashMap<String, List<Double>> mapStudentGrades) {
        String output = "";

        for (Map.Entry<String, List<Double>> e : mapStudentGrades.entrySet()) {
            double avg = e.getValue().stream()
                    .mapToDouble(Double::valueOf)
                    .average()
                    .orElse(0.0);

            if (4.50 <= avg) output += FORMAT_NEW_LINE.formatted(e.getKey(), avg);
        }

        IO.print(output.trim());
    }
}
