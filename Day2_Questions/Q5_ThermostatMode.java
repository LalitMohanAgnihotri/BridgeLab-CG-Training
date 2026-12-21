package Day2_Questions;
import java.util.Scanner;
public class Q5_ThermostatMode {
   public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char sea = sc.next().charAt(0);
        int temp = sc.nextInt();

        String mode;
        String seaName;

        if (sea == 'S') {
            seaName = "Summer";

            if (temp > 28) {
                mode = "High Cool";
            } else if (temp >= 23) {
                mode = "Eco Cool";
            } else {
                mode = "Fan Only";
            }

        } else if (sea == 'W') {
            seaName = "Winter";

            if (temp < 16) {
                mode = "High Heat";
            } else if (temp <= 22) {
                mode = "Eco Heat";
            } else {
                mode = "Fan Only";
            }

        } else {
            System.out.println("Invalid Season");
            return;
        }
      System.out.println("Season: " + seaName + " | Temp: " + temp + " C -> Mode: " + mode);
    }
}
