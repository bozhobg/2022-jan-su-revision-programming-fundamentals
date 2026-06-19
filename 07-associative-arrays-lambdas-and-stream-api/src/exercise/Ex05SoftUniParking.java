package exercise;

import java.util.LinkedHashMap;

class Ex05SoftUniParking {

    private final static String REGISTER_ERROR_MESSAGE_FORMAT = "ERROR: already registered with plate number %s";
    private final static String REGISTER_MESSAGE_FORMAT = "%s registered %s successfully";
    private final static String UNREGISTER_ERROR_MESSAGE_FORMAT = "ERROR: user %s not found";
    private final static String UNREGISTER_MESSAGE_FORMAT = "%s unregistered successfully";
    private final static String OUTPUT_FORMAT = "%s => %s";

    void main() {
        int n = Integer.parseInt(IO.readln());
        LinkedHashMap<String, String> register = new LinkedHashMap<>();

        for (int i = 0; i < n; i++) {
            String[] data = IO.readln().split("\\s+");
            String command = data[0];
            String user = data[1];

            switch (command) {
                case "register":
                    String plate = data[2];

                    if (register.containsKey(user)) {
                        IO.println(REGISTER_ERROR_MESSAGE_FORMAT.formatted(register.get(user)));
                    } else {
                        register.put(user, plate);
                        IO.println(REGISTER_MESSAGE_FORMAT.formatted(user, plate));
                    }
                    break;

                case "unregister":

                    if (!register.containsKey(user)) {
                        IO.println(UNREGISTER_ERROR_MESSAGE_FORMAT.formatted(user));
                    } else {
                        register.remove(user);
                        IO.println(UNREGISTER_MESSAGE_FORMAT.formatted(user));
                    }
                    break;
            }
        }

        register.entrySet().stream()
                .map(e -> OUTPUT_FORMAT.formatted(e.getKey(), e.getValue()))
                .forEach(IO::println);
    }
}
