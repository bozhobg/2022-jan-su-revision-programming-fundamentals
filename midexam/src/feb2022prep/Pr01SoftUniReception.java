void main() {
    int[] employeesEfficiency = new int[3];

    for (int i = 0; i < employeesEfficiency.length; i++) {
        employeesEfficiency[i] = Integer.parseInt(IO.readln());
    }

    int studentsCount = Integer.parseInt(IO.readln());
    int studentsPerHour = 0;

    for (int e : employeesEfficiency) {
        studentsPerHour += e;
    }

    int hours = 0;

    while (studentsCount > 0) {
        hours++;
        if (hours % 4 == 0) continue;

        studentsCount -= studentsPerHour;
    }

    System.out.printf("Time needed: %dh.", hours);
}