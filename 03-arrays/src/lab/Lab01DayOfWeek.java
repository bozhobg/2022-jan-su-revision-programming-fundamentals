void main() {
    String[] weekdays = {
            "Monday",
            "Tuesday",
            "Wednesday",
            "Thursday",
            "Friday",
            "Saturday",
            "Sunday"
    };

    int day = Integer.parseInt(IO.readln());

    if (day < 1 || day > 7) {
        IO.println("Invalid Day!");
    } else {
        IO.println(weekdays[day - 1]);
    }
}