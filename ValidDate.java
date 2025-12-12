import java.util.Scanner;

public class ValidDate {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        keyboard.useDelimiter("/|\\n"); // split by "/" or newline

        System.out.print("Enter a date (mm/dd/yyyy): ");
        int month = keyboard.nextInt();
        int day = keyboard.nextInt();
        int year = keyboard.nextInt();

        boolean valid = true;
        String reason = "";

        // Check month
        if (month < 1 || month > 12) {
            valid = false;
            reason = "Months must be 1 to 12.";
        } else {
            int maxDays;
            switch (month) {
                case 4: case 6: case 9: case 11:
                    maxDays = 30;
                    break;
                case 2:
                    // Leap year check
                    if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
                        maxDays = 29;
                    } else {
                        maxDays = 28;
                    }
                    break;
                default:
                    maxDays = 31;
            }

            if (day < 1 || day > maxDays) {
                valid = false;
                if (month == 2 && day == 29 && !((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0))) {
                    reason = "Cannot have 29 or more days in a non-leap year.";
                } else if (day > maxDays) {
                    reason = "Cannot have " + day + " days in this month.";
                }
            }
        }

        if (valid) {
            System.out.println(month + "/" + day + "/" + year + " is a valid date.");
        } else {
            System.out.println(month + "/" + day + "/" + year + " is not a valid date. " + reason);
        }
    }
}