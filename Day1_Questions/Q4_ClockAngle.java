// Clock Angle Between Hour and Minute Hands

// Hour angle = (hour % 12) * 30 + minute * 0.5
// Minute angle = minute * 6
// Smaller angle = absolute difference, and if above 180 then 360 minus it.

// Sample Input:
// Time: 3:30

// Sample Output:
// Smaller Hand Angle at 3:30 -> 75.0 degrees
package Day1_Questions;
import java.util.Scanner;
public class Q4_clockAngle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Hour: ");
        int hour = sc.nextInt();

        System.out.print("Enter Minute: ");
        int minute = sc.nextInt();

        if (hour < 0 || hour > 23 || minute < 0 || minute > 59) {
            System.out.println("Invalid Time!");
            sc.close();
            return;
        }

        double hourAngle = (hour % 12) * 30 + minute * 0.5;
        double minuteAngle = minute * 6;

        double angle = Math.abs(hourAngle - minuteAngle);

        if (angle > 180) {
            angle = 360 - angle;
        }

        System.out.printf("Smaller Hand Angle at %d:%02d -> %.1f degrees%n",hour, minute, angle);
      }

}