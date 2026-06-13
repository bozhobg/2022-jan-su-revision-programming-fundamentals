static class Student {
    private final String firstName;
    private final String lastName;
    private final int age;
    private final String town;

    public Student(String firstName, String lastName, int age, String town) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.town = town;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getAge() {
        return age;
    }

    public String getTown() {
        return town;
    }
}

void main() {
    List<Student> students = readStudents();

    String fromTown = IO.readln();
    students.stream()
            .filter(s -> fromTown.equals(s.getTown()))
            .forEach(s -> IO.println(
                    "%s %s is %d years old!".formatted(s.getFirstName(), s.getLastName(), s.getAge())));
}

private List<Student> readStudents() {
    List<Student> students = new ArrayList<>();
    String input = IO.readln();

    while (!"end".equals(input)) {
//        John Smith 15 Sofia
        String[] split = input.split("\\s+");
        students.add(new Student(split[0], split[1], Integer.parseInt(split[2]), split[3]));

        input = IO.readln();
    }

    return students;
}