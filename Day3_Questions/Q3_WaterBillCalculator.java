package Day3_Questions;

import java.util.Scanner;

public class Q3_WaterBillCalculator {
  public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Usage (KL): ");
        double usageInKl = scanner.nextDouble();

        if (usageInKl < 0) {
            System.out.println("Invalid Usage.Enter a value of 0 or more.");
        }else{
            double usageCharge;

            if(usageInKl <= 20) {
                usageCharge = usageInKl * 15;
            }else if (usageInKl <= 50) {
                usageCharge = (20 * 15) + ((usageInKl - 20) * 28);
            }else {
                usageCharge = (20 * 15) + (30 * 28) + ((usageInKl - 50) * 42);
            }
            double rebate = 0;
            if(usageInKl < 15) {
                rebate = 100;
            }
            double levy = 0;
            if(usageInKl > 60) {
                levy = usageCharge * 0.12;
            }
            double totalBill = usageCharge + levy - rebate;

            System.out.printf("Usage Charge: Rs %.2f | " , usageCharge);
            System.out.printf("Levy (12%%): Rs %.2f | " , levy);
            System.out.printf("Total Bill: Rs %.2f | " , totalBill);

            if(rebate > 0) {
                System.out.printf("Conservation Rebate Applied: Rs %.2f%n" , rebate);
            }
        }

}
}
