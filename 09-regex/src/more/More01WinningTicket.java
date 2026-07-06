package more;

import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

class More01WinningTicket {

    void main() {
        String[] tickets = IO.readln().split("[,\\s]+");
        Arrays.stream(tickets).forEach(t -> IO.println(getTicketResult(t)));
    }

    private String getTicketResult(String ticket) {

        if (!isLengthValid(ticket)) return "invalid ticket";

        return compareHalves(ticket);
    }

    private String compareHalves(String ticket) {
//        @, #, $, ^ - winning symbols 6 times in left and right half
//        left and right x6 uninterrupted repeat - winning
//        left and right x10 uninterrupted repeat - jackpot

        String regex = "^(.*(?<match>[@#$^]{6,10}+).*)(?=.{10})(.*(\\k<match>).*)(?!.{10})$";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(ticket);

        if (!matcher.find()) return "ticket %s - no match".formatted(ticket);

        String winningString = matcher.group("match");
        String jackpotAppend = " Jackpot!";
        char winningSymbol = winningString.charAt(0);
        int winningLength = winningString.length();


        return "ticket \"%s\" - %d%c%s".formatted(
                        ticket,
                        winningLength,
                        winningSymbol,
                        winningLength == 10 ? jackpotAppend : ""
                );
    }

    private boolean isLengthValid(String ticket) {
        String validLengthRegex = ".{20}";
        Pattern validLengthPattern = Pattern.compile(validLengthRegex);
        Matcher validLengthMatcher = validLengthPattern.matcher(ticket);
        return validLengthMatcher.find();
    }
}
