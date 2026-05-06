void main() {
//    reading data
    int stringsCount = Integer.parseInt(IO.readln());
    String[] strings = new String[stringsCount];

    for (int l = 0; l < stringsCount; l++) {
        strings[l] = IO.readln();
    }

//    encrypting data
    int[] allEncrypted = new int[stringsCount];

    for (int i = 0; i < stringsCount; i++) {
        String string = strings[i];
        int stringLength = string.length();
        int stringEncryption = 0;
        
        for (int j = 0; j < stringLength; j++) {
            char c = string.charAt(j);

            stringEncryption += switch (c) {
                case 'a', 'e', 'i', 'o', 'u' -> (int) c * stringLength;
                default -> (int) c / stringLength;
            };
        }
        
        allEncrypted[i] = stringEncryption;
    }

//    sorting array: selection sort algo
    for (int i = allEncrypted.length - 1; i >= 0; i--) {
        int encrypted = allEncrypted[i];
        int max = -1;
        int indexMax = -1;

        for (int j = 0; j <= i; j++) {
            int e = allEncrypted[j];
            if (e > max) {
                max = e;
                indexMax = j;
            }
        }

        int temp = allEncrypted[i];
        allEncrypted[i] = max;
        allEncrypted[indexMax] = temp;
    }

//    output
    for (int e : allEncrypted) {
        IO.println(e);
    }
}