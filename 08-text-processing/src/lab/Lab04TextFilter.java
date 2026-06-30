package lab;

class Lab04TextFilter {

    void main() {
        String[] banWords = IO.readln().split("[,.]\\s");
        String toRedact = IO.readln();

        for (String w : banWords)
            while (toRedact.contains(w)) toRedact = toRedact.replaceAll(w, "*".repeat(w.length()));

        IO.println(toRedact);
    }
}
