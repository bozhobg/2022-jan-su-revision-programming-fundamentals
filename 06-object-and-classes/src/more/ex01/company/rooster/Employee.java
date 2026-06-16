package more.ex01.company.rooster;

class Employee {
    private String name; // mandatory
    private double salary; // mandatory
    private String position; // mandatory
    private String department; // mandatory
    private String email;
    private Integer age;

    Employee(String... params) {
        this(params[0], params[1], params[2], params[3]);

        if (params.length == 5) this.setEmailOrAge(params[4]);

        if (params.length >= 6) {
            this.setEmail(params[4]);
            this.setAge(Integer.parseInt(params[5]));
        }
    }

    private Employee(String name, String salary, String position, String department) {
        this.name = name;
        this.salary = Double.parseDouble(salary);
        this.position = position;
        this.department = department;
        this.setDefaultEmail();
        this.setDefaultAge();
    }

    private Employee(String name, String salary, String position, String department, String emailOrAge) {
        this(name, salary, position, department);

        try {
            int age = Integer.parseInt(emailOrAge);
            this.setAge(age);
            this.setDefaultEmail();
        } catch (NumberFormatException e) {
            this.setEmail(emailOrAge);
            this.setDefaultAge();
        }
    }

    private Employee(String name, String salary, String position, String department, String email, String age) {
        this(name, salary, position, department);

        this.setEmail(email);
        this.setAge(Integer.parseInt(age));
    }

    String getName() {
        return name;
    }

    double getSalary() {
        return salary;
    }

    String getPosition() {
        return position;
    }

    String getDepartment() {
        return department;
    }

    String getEmail() {
        return email;
    }

    private void setEmailOrAge(String emailOrAge) {
        try {
            int age = Integer.parseInt(emailOrAge);
            this.setAge(age);
            this.setDefaultEmail();
        } catch (NumberFormatException e) {
            this.setEmail(emailOrAge);
            this.setDefaultAge();
        }
    }

    void setEmail(String email) {
        this.email = email;
    }

    private void setDefaultEmail() {
        this.email = "n/a";
    }

    Integer getAge() {
        return age;
    }

    void setAge(int age) {
        this.age = age;
    }

    private void setDefaultAge() {
        this.age = -1;
    }

    @Override
    public String toString() {
//        name salary email and age
        return "%s %.2f %s %d".formatted(this.getName(), this.getSalary(), this.getEmail(), this.getAge());
    }
}