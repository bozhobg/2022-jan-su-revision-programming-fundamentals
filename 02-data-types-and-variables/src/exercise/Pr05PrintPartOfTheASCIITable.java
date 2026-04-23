void main() {
    int start = Integer.parseInt(IO.readln());
    int end = Integer.parseInt(IO.readln());
    String result = "";

    for (int i = start; i <= end; i++) {
        result += (char) i + " ";
    }

    IO.println(result);
}