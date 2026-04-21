void main() {
    char c = IO.readln().charAt(0);

//    upper [65, 90], lower [97, 122]
    if (65 <= c && c <= 90) {
        IO.println("upper-case");
    }

    if (97 <= c && c <= 122) {
        IO.println("lower-case");
    }
}