package exam042020apr04;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

class Pr02FancyBarcodes {

    void main() {
        int lines = Integer.parseInt(IO.readln());

        for (int l = 0; l < lines; l++) {
            String input = IO.readln();
            String regexBarcode = "^@#+([A-Z][A-Za-z0-9]{4,}[A-Z])@#+$";
            Pattern patternBarcode = Pattern.compile(regexBarcode, Pattern.MULTILINE);
            Matcher matcherBarcode = patternBarcode.matcher(input);

            if (!matcherBarcode.find()) {
                IO.println("Invalid barcode");
                continue;
            }

            String regexDigit = "\\d";
            Pattern patternDigit = Pattern.compile(regexDigit);
            Matcher matcherDigit = patternDigit.matcher(input);
            StringBuilder barcode = new StringBuilder();

            while (matcherDigit.find()) barcode.append(matcherDigit.group());

            if (barcode.isEmpty()) barcode.append("00");
            IO.println("Product group: %s".formatted(barcode));
        }
    }
}
