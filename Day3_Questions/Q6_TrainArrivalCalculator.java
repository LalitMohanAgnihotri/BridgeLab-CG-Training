package Day3_Questions;

import java.util.Scanner;

public class Q6_TrainArrivalCalculator {
   public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Departure Hour (0-23): ");
        int departureHour = scanner.nextInt();
        System.out.print("Departure Minute (0-59): ");
        int departureMinute = scanner.nextInt();
        System.out.print("Travel Duration (minutes): ");
        int travelDuration = scanner.nextInt();

        if (departureHour < 0 || departureHour > 23
                || departureMinute < 0 || departureMinute > 59
                || travelDuration < 0) {
            System.out.println("Invalid input. Hour must be 0-23, minute 0-59 and duration 0 or more.");
        } else {
            int totalMinutes = (departureHour * 60 + departureMinute) + travelDuration;
            int daysAhead = totalMinutes / 1440;
            int remainingMinutes = totalMinutes % 1440;
            int arrivalHour = remainingMinutes / 60;
            int arrivalMinute = remainingMinutes % 60;

            String dayNote;
            if (daysAhead == 0) {
                dayNote = "same day";
            } else if (daysAhead == 1) {
                dayNote = "+1 day";
            } else {
                dayNote = "+" + daysAhead + " days";
            }

            System.out.printf("Arrival Time: %02d:%02d (%s)%n", arrivalHour, arrivalMinute, dayNote);
        }
      }
}
