void main() {
    String username = IO.readln();
    String password = "";

    for (int i = username.length() - 1; i >= 0; i--) {
        password += username.charAt(i);
    }

    for (int i = 0; i < 4; i++) {
        String passwordInput = IO.readln();

        if (passwordInput.equals(password)) {
            System.out.printf("User %s logged in.", username);
            return;
        } else if (i != 3) {
            System.out.println("Incorrect password. Try again.");
        } else {
            System.out.printf("User %s blocked!", username);
        }
    }
}
