/**
 * Question 3a - Debug
 * The program determines the day of the week based on user input.
 * Users are prompted to enter a weekday number (1-7), and the program validates
 * the input and prints the corresponding day of the week. If the input is invalid,
 * an appropriate error message is displayed.
 */

import java.util.Scanner;

public class Question3a {

    public static void main(String[] args) {
        System.out.println(getWeekday());
    }

    public static String getWeekday() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a weekday number (1-7): ");
        int dayNumber = scanner.nextInt();

        if (dayNumber >= 1 && dayNumber <= 7) {
            if (dayNumber == 7) {
                return "Sunday!";
            } else if (dayNumber == 1) {
                return "Monday!";
            } else if (dayNumber == 3) {
                return "Wednesday!";
            } else if (dayNumber == 4) {
                return "Thursday!";
            } else if (dayNumber == 5) {
                return "Friday!";
            } else if (dayNumber == 2) {
                return "Tuesday!";
            } else {
                return "Saturday!";
            }

        } else {
            return "Invalid";
        }
    }
}
