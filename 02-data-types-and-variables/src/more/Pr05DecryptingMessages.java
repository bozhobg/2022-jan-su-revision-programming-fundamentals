package more;

import java.util.Scanner;

public class Pr05DecryptingMessages {
    public static void main(String[] args) {
        final Scanner SCANNER = new Scanner(System.in);
        int key = Integer.parseInt(SCANNER.nextLine());
        int n = Integer.parseInt(SCANNER.nextLine());
        String decrypted = "";

        for (int i = 0; i < n; i++) {
            char c = SCANNER.nextLine().charAt(0);
            decrypted += (char) (c + key);
        }

        System.out.println(decrypted);
    }
}
