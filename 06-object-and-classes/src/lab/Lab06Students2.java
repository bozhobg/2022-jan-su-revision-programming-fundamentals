class Student {
    private String firstName;
    private String lastName;
    private int age;
    private String town;

    public Student(String firstName, String lastName, int age, String town) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.town = town;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getTown() {
        return town;
    }

    public void setTown(String town) {
        this.town = town;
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
//        John Smith 15 Sofia - rewrite data for the same first and last name
        String[] split = input.split("\\s+");
        Student newStudent = new Student(split[0], split[1], Integer.parseInt(split[2]), split[3]);

        Predicate<Student> pred = s ->
                s.getFirstName().equals(newStudent.getFirstName())
                && s.getLastName().equals(newStudent.getLastName());

//        changeByUpdatingExistingObject(students, pred, newStudent);
        changeByReplacingExistingObject(students, pred, newStudent);

        input = IO.readln();
    }

    return students;
}

private void changeByUpdatingExistingObject(List<Student> students, Predicate<Student> pred, Student newStudent) {
    Student existing = students.stream().filter(pred).findFirst().orElse(null);

    if (existing == null) {
        students.add(newStudent);
    } else {
//            by changing field properties (state) of (existing object) student in the list
        existing.setAge(newStudent.getAge());
//        Since nested class is member of the top level class and both have access to their private methods
//        Main static method has access to the members of the non-static nested class
        existing.age = newStudent.age;
        existing.setTown(newStudent.getTown());
    }
}

private void changeByReplacingExistingObject(List<Student> students, Predicate<Student> pred, Student newStudent) {
//    by changing existing reference (reference to the new object(student instance))
    int existingIndex = getIndexByFirstAndLastName(students, pred, newStudent);

    if (existingIndex == -1) students.add(newStudent);
    else students.set(existingIndex, newStudent);
}

private int getIndexByFirstAndLastName(List<Student> students, Predicate<Student> pred, Student newStudent) {
    for (int i = 0; i < students.size(); i++) if (pred.test(students.get(i))) return i;

    return -1;
}
