package exercise.ex05.students;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class Ex05Students {

    void main() {
        List<Student> students = readStudents(Integer.parseInt(IO.readln()));
        students.stream()
                .sorted(Comparator.comparing(Student::getGrade).reversed())
                .forEach(IO::println);
    }

    private List<Student> readStudents(int n) {
        List<Student> students = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String input = IO.readln();
//            TODO: Non Breaking Space
//            IO.println((int) input.charAt(5)); -> 160 : Non Breaking Space
            String[] split = input.split("\\s+");
            students.add(new Student(split[0], split[1], Double.parseDouble(split[2])));
        }

        return students;
    }
}
