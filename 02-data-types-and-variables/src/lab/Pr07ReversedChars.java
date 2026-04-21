void main() {
    String result = "";
    for (int i = 0; i < 3; i++) {
        if (i == 0) {
            result = IO.readln() + result;
        } else {
            result = IO.readln() + " " + result;
        }
    }

    IO.readln(result);
}