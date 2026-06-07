void main() {
    List<String> lessons = Arrays.stream(IO.readln().split(",\\s"))
            .collect(Collectors.toList());
    String input = IO.readln();

    while (!"course start".equals(input)) {
        String[] commands = input.split(":");

        switch (commands[0]) {
            case "Add":
                addLesson(lessons, commands[1]);
                break;
            case "Insert":
                insertLesson(lessons, commands[1], Integer.parseInt(commands[2]));
                break;
            case "Remove":
                removeLesson(lessons, commands[1]);
                break;
            case "Swap":
                swapLessons(lessons, commands[1], commands[2]);
                break;
            case "Exercise":
                addExercise(lessons, commands[1]);
                break;
        }

//        IO.println("===   " + lessons + "   ===");

        input = IO.readln();
    }

    for (int i = 0; i < lessons.size(); i++) IO.println("%d. %s".formatted(i + 1, lessons.get(i)));
}

private void addExercise(List<String> lessons, String lesson) {
    String lessonExercise = lesson + "-Exercise";
    int index = lessons.indexOf(lessonExercise);

    if (index != -1) return;

    index = lessons.indexOf(lesson);

    if (index != -1) {
        lessons.add(index + 1, lessonExercise);
    } else {
        lessons.add(lesson);
        lessons.add(lessonExercise);
    }
}

private void swapLessons(List<String> lessons, String lesson1, String lesson2) {
    int index1 = lessons.indexOf(lesson1);
    int index2 = lessons.indexOf(lesson2);

    String lesson1Exercise = lesson1 + "-Exercise";
    String lesson2Exercise = lesson2 + "-Exercise";

    if (index1 == -1 || index2 == -1) return;

    if (index1 > index2) {
        int temp = index1;
        index1 = index2;
        index2 = temp;
    }

//    save exercise states, remove and update indices
    boolean hasLesson1Exercise = hasLessonExercise(lessons, index1);
    if (hasLesson1Exercise) {
        lessons.remove(index1 + 1);
        index2--;
    }
    boolean hasLesson2Exercise = hasLessonExercise(lessons, index2);
    if (hasLesson2Exercise) lessons.remove(index2 + 1);

//    swap lessons
    lessons.set(index1, lesson2);
    lessons.set(index2, lesson1);

    if (hasLesson1Exercise) lessons.add(index2 + 1, lesson1Exercise);
    if (hasLesson2Exercise) lessons.add(index1 + 1, lesson2Exercise);
}

private boolean hasLessonExercise(List<String> lessons, int lessonIndex) {
    String lesson = lessons.get(lessonIndex);
    String expectedExercise = lesson + "-Exercise";

    return lessonIndex != lessons.size() - 1 && expectedExercise.equals(lessons.get(lessonIndex + 1));
}

private void removeLesson(List<String> lessons, String lesson) {
    int index = lessons.indexOf(lesson);
    if (index == -1) return;

    lessons.remove(index);
    boolean hasExercise = lessons.contains(lesson + "-Exercise");
    if (hasExercise) lessons.remove(index);
}

private void insertLesson(List<String> lessons, String lesson, int index) {
//    TODO: validate index
    if (!lessons.contains(lesson)) lessons.add(index, lesson);
}

private void addLesson(List<String> lessons, String lesson) {
    if (!lessons.contains(lesson)) lessons.add(lesson);
}