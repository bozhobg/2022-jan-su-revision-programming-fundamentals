void main() {

    int[] studentAttendances = new int[Integer.parseInt(IO.readln())];
    double[] studentBonus = new double[studentAttendances.length];
    int lecturesCount = Integer.parseInt(IO.readln());
    int bonus = Integer.parseInt(IO.readln());

    double maxBonus = Double.MIN_VALUE;
    int maxBonusStudent = -1;

    for (int s = 0; s < studentAttendances.length; s++) {
        studentAttendances[s] = Integer.parseInt(IO.readln());
        studentBonus[s] = 1d * studentAttendances[s] / lecturesCount * (5 + bonus);
        if (maxBonus < studentBonus[s]) {
            maxBonus = studentBonus[s];
            maxBonusStudent = s;
        }
    }

    IO.println(String.format(
            "Max Bonus: %d.\n" +
                    "The student has attended %d lectures.\n",
            Math.round(maxBonus), studentAttendances[maxBonusStudent]
    ));
}
