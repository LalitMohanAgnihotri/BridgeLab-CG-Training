// """
// Freight Cargo Multi-Zone Distance and Hazard Tariff

// Zone rates per kg: N=12, S=15, E=18, W=14.
// Base = weight x zone rate.
// If weight > 50 kg, add 10% of base (heavy fee).
// If hazardous, add flat Rs 500 escort fee.
// If priority overnight, multiply combined total by 1.25.

// Sample Input:
// Zone: 'E' | Weight: 60 kg | Hazardous: Yes | Priority: Yes

// Sample Output:
// Zone Base Charge  : Rs 1080.00
// Heavy Fee (10%)   : Rs 108.00
// Hazard Escort Fee : Rs 500.00
// Priority Total    : Rs 2110.00

package Day1_Questions;
import java.util.Scanner;
public class Q2_FreightTariff {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Zone (N/S/E/W): ");
        char zone = sc.next().toUpperCase().charAt(0);

        System.out.print("Enter Weight (kg): ");
        double weight = sc.nextDouble();

        System.out.print("Is Hazardous? (Yes/No): ");
        boolean hazardous = sc.next().equalsIgnoreCase("Yes");

        System.out.print("Is Priority Overnight? (Yes/No): ");
        boolean priority = sc.next().equalsIgnoreCase("Yes");

        double rate = 0;

        switch (zone) {
            case 'N':
                rate = 12;
                break;
            case 'S':
                rate = 15;
                break;
            case 'E':
                rate = 18;
                break;
            case 'W':
                rate = 14;
                break;
            default:
                System.out.println("Invalid Zone!");
                sc.close();
                return;
        }

        double base = weight * rate;
        double heavyFee = 0;
        double escortFee = 0;

        if (weight > 50) {
            heavyFee = base * 0.10;
        }

        if (hazardous) {
            escortFee = 500;
        }

        double total = base + heavyFee + escortFee;

        if (priority) {
            total = total * 1.25;
        }

        System.out.printf("Zone Base Charge  : Rs %.2f%n", base);
        System.out.printf("Heavy Fee (10%%)   : Rs %.2f%n", heavyFee);
        System.out.printf("Hazard Escort Fee : Rs %.2f%n", escortFee);

        if (priority) {
            System.out.printf("Priority Total    : Rs %.2f%n", total);
        } else {
            System.out.printf("Total Charge      : Rs %.2f%n", total);
        }
    }
}

