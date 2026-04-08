import java.util.Scanner;

private final Scanner SC = new Scanner(System.in);

void main() {
    System.out.print("Hour: ");
    int hour = Integer.parseInt(SC.nextLine());

    System.out.print("Minutes: ");
    int minutes = Integer.parseInt(SC.nextLine());

    if (!(hour >= 0 && hour <= 23) || !(minutes >= 0 && minutes <= 59)) {
        System.out.println("Invalid hours or minutes!");
        return;
    }

//    solution(hour, minutes);
    demoSolution(hour, minutes);
}

void demoSolution(int hour, int minutes) {
    minutes += 30;

    if (minutes > 59) {
        minutes -= 60;
        hour++;
    }

    if (hour > 23) hour = 0;

    if (minutes < 10) {
        System.out.printf("%d:%02d", hour, minutes);
    } else {
        System.out.printf("%d:%d", hour, minutes);
    }
}

void solution(int hour, int minutes) {
//    mine if-else with nested conditionals solution, only "if" should've been used, as show at presentation (kind of much more elegant)

    if (minutes >= 30) {
        minutes = minutes - 30;
        if (hour != 23) {
            hour++;
        } else {
            hour = 0;
        }
    } else {
        minutes += 30;
    }

    System.out.printf("%02d:%02d", hour, minutes);
}