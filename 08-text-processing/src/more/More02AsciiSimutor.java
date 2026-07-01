package more;

class More02AsciiSimutor {

    void main() {
        char min = IO.readln().charAt(0);
        char max = IO.readln().charAt(0);

        if (min > max) {
            char temp = max;
            max = min;
            min = temp;
        }

        char[] input = IO.readln().toCharArray();
        int sum = 0;
//        TODO: inclusive or exclusive
        for (char c : input) if (min < c && c < max) sum += c;
        IO.println(sum);
    }
}
