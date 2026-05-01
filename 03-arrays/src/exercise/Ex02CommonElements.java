void main() {
    String[] firstArr = IO.readln().split(" ");
    String[] secondArr = IO.readln().split(" ");

    for (String e2 : secondArr) {
        for (String e1 : firstArr) {
            if (e2.equals(e1)) {
                IO.print(e2 + " ");
            }
        }
    }
}