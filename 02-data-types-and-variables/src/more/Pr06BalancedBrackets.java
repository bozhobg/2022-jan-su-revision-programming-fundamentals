package more;

import java.util.Scanner;

public class Pr06BalancedBrackets {
    public static void main(String[] args) {
        final Scanner SCANNER = new Scanner(System.in);
        int n = Integer.parseInt(SCANNER.nextLine());
//        true -> (), ((()))
//        false -> ((,)),)(

        boolean isBalanced = true;
        int openBrackets = 0;

        for (int i = 0; i < n; i++) {
            String input = SCANNER.nextLine();

            if (input.length() == 1) {
                char c = input.charAt(0);

                if (isBalanced) {
                    if (c == '(') {
                        isBalanced = false;
                        openBrackets++;
                    }

                    if (c == ')') {
                        isBalanced = false;
                        break;
                    }
                } else {
                    if (c == '(') {
                        openBrackets++;
                    }

                    if (c == ')') {
                        openBrackets--;
                        if (openBrackets == 0) {
                            isBalanced = true;
                        }
                    }
                }
            }
        }

        System.out.println(isBalanced ? "BALANCED" : "UNBALANCED");
    }
}
