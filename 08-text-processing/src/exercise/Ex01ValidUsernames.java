package exercise;

class Ex01ValidUsernames {

    void main() {
        String[] usernames = IO.readln().split(", ");

//        • Has a length between 3 and 16 characters.
//        • Contains only letters, numbers, hyphens, and underscores.

        for (String u : usernames) {
//            if (isNotValidLength(u)) continue;
//            if (isNotOfValidCharacters(u)) continue;
            if (!u.matches("[A-Za-z0-9\\-_]{3,16}")) continue;

            IO.println(u);
        }
    }

    private boolean isNotOfValidCharacters(String username) {

        for (char c : username.toCharArray()) {
//            if all false not valid character => return true!
            if (!(c == 45
                    || (48 <= c && c <= 57)
                    || (65 <= c && c <= 90)
                    || c == 95
                    || (97 <= c && c <= 122)
            )) return true;
        }

        return false;
    }

    private boolean isNotValidLength(String username) {
        int length = username.length();
        return length < 3 || 16 < length;
    }
}
