void main() {
/*
    1    2    3
        abc  def
    4    5    6
   ghi  jkl  mno
    7    8    9
   pqrs tuv  wxyz
        0
      space
*/

    Scanner SCANNER = new Scanner(System.in);
    int inputsCount = Integer.parseInt(SCANNER.nextLine());

    for (int i = 0; i < inputsCount; i++) {
        String input = SCANNER.nextLine();
        int length = input.length();
        int digits = Integer.parseInt(input);
        int digit = digits % 10;

        /*
        space = 32
        a = 97 to z = 122
        formula = 97 + length - 1 + 3 * (digit - 2)
         */

        int offset = 0;
        if (digit > 7) offset++;

        int result = digit == 0
                ? 32
                : 97 + length - 1 + 3 * (digit - 2) + offset;

        System.out.print((char) result);
    }
}