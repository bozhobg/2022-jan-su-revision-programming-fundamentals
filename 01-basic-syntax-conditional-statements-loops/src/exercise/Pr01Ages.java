void main() {
    int age =Integer.parseInt(IO.readln());
    String result = "";

    if (0 <= age && age <= 2) {
        result = "baby";
    } else if (age <= 13) {
        result = "child";
    } else if (age <= 19) {
        result = "teenager";
    } else if (age <= 65) {
        result = "adult";
    } else if (age >= 66) {
        result = "elder";
    }

    IO.println(result);
}