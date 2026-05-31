void main() {
    int n = Integer.parseInt(IO.readln());
    List<String> guestList = new ArrayList<>();

    for (int i = 0; i < n; i++) {
        String[] commands = IO.readln().split(" ");
        String guestName = commands[0];
        boolean isGuestAttending = guestList.contains(guestName);

        switch (commands[2]) {
            case "going!":
                if (isGuestAttending) IO.println("%s is already in the list!".formatted(guestName));
                else guestList.add(guestName);
                break;

            case "not":
                if (!isGuestAttending) IO.println("%s is not in the list!".formatted(guestName));
                else guestList.remove(guestName);
                break;
        }
    }

    IO.println(String.join("\n", guestList));
}