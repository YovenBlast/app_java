import java.time.LocalDateTime;
import java.time.DateTimeException;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class DateTimeAdjustment {

    // Check leap year
    public static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Input date and time
            System.out.print("Enter Year (yyyy): ");
            int year = sc.nextInt();

            System.out.print("Enter Month (1-12): ");
            int month = sc.nextInt();

            System.out.print("Enter Day (1-31): ");
            int day = sc.nextInt();

            System.out.print("Enter Hour (0-23): ");
            int hour = sc.nextInt();

            System.out.print("Enter Minute (0-59): ");
            int minute = sc.nextInt();

            System.out.print("Enter Second (0-59): ");
            int second = sc.nextInt();

            // Create date-time object (validates automatically)
            LocalDateTime dateTime =
                    LocalDateTime.of(year, month, day, hour, minute, second);

            // Leap year check
            System.out.println("\nLeap Year: " + isLeapYear(year));

            // Time to add
            System.out.print("\nAdd Hours: ");
            int addHours = sc.nextInt();

            System.out.print("Add Minutes: ");
            int addMinutes = sc.nextInt();

            System.out.print("Add Seconds: ");
            int addSeconds = sc.nextInt();

            // Adjust time
            dateTime = dateTime
                    .plusHours(addHours)
                    .plusMinutes(addMinutes)
                    .plusSeconds(addSeconds);

            // Display result
            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

            System.out.println("\nAdjusted Date & Time:");
            System.out.println(dateTime.format(formatter));

        } catch (DateTimeException e) {
            System.out.println("\n❌ Invalid Date or Time Entered!");
        } catch (Exception e) {
            System.out.println("\n❌ Invalid Input!");
        } finally {
            sc.close();
        }
    }
}
