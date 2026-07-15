package exam042020apr04;

class Pr01PasswordReset {
    void main() {
        StringBuilder password = new StringBuilder(IO.readln());
        String input = IO.readln();

        while (!"Done".equals(input)) {
            String[] split = input.split("\\s");
            String command = split[0];

            switch (command) {
                case "TakeOdd":
                    takeOdd(password);
                    break;
                case "Cut":
//                    Cut {index} {length}
                    cutFirstOccurrence(password, Integer.parseInt(split[1]), Integer.parseInt(split[2]));
                    break;
                case "Substitute":
//                    Substitute {substring} {substitute}
                    substituteSubstring(password, split[1], split[2]);
                    break;
            }

            input = IO.readln();
        }

        IO.println("Your password is: %s".formatted(password));
    }

    private void substituteSubstring(StringBuilder password, String substring, String substitute) {
        int i = password.indexOf(substring);

        if (i == -1) {
            IO.println("Nothing to replace!");
            return;
        }

//        TODO: to string and replace with regex. With each iteration string changes and might have a new match after deletion
        while (i != -1) {
            password.replace(i, i + substring.length(), substitute);
            i = password.indexOf(substring);
        }

        IO.println(password);
    }

    private void cutFirstOccurrence(StringBuilder password, int index, int length) {
        String substring = password.substring(index, index + length);
        int firstIndex = password.indexOf(substring);
        password.delete(firstIndex, firstIndex + length);
        IO.println(password);
    }

    private void takeOdd(StringBuilder password) {
        boolean isNextOdd = false;
        for (int i = 0; i < password.length(); i++) {
            if (!isNextOdd) {
                isNextOdd = true;
                password.deleteCharAt(i);
                i--;
            } else {
                isNextOdd = false;
            }
        }

        IO.println(password);
    }

    private StringBuilder getOdds(StringBuilder password) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < password.length(); i++) if (i % 2 != 0) result.append(password.charAt(i));
        return result;
    }
}
