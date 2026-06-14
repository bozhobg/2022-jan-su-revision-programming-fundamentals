package exercise.ex05.students;

class Student {
    private final String firstName;
    private final String lastName;
    private final double grade;

    Student(String firstName, String lastName, double grade) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.grade = grade;
    }

    String getFirstName() {
        return this.firstName;
    }

    String getLastName() {
        return this.lastName;
    }

    double getGrade() {
        return this.grade;
    }

    @Override
    public String toString() {
        return String.format( "%s %s: %.2f", this.firstName, this.lastName, this.grade);
    }
}
