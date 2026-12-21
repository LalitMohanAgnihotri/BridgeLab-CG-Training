package Day2_Questions;
import java.util.Scanner;
public class Q3_HotelTariff {
  public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        char room = sc.next().charAt(0);
        int night = sc.nextInt();
        boolean pSeason = true;
        boolean weekend = true;
        boolean breakfast = true;

        double bRate = 0;

        if (room == 'S') {
            bRate = 2500;
        } else if (room == 'D') {
            bRate = 4000;
        } else if (room == 'U') {
            bRate = 7000;
        }

        if (pSeason) bRate = bRate + (bRate * 0.25);
        if (weekend) bRate += 500;
        if (breakfast) bRate += 350;


        double total = bRate * night;

        System.out.println("Nightly Rate : Rs " + bRate);
        System.out.println("Total: Rs " + total);
    }
}
