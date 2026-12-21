package Day3_Questions;

import java.util.Scanner;

public class Q7_ParcelPriorityAssigner {
   public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Fragile (Yes/No): ");
        String fragileAnswer = scanner.next();
        System.out.print("Perishable (Yes/No): ");
        String perishableAnswer = scanner.next();
        System.out.print("Express (Yes/No): ");
        String expressAnswer = scanner.next();
        System.out.print("Distance (km): ");
        double distanceInKm = scanner.nextDouble();

        boolean isFragileValid = fragileAnswer.equalsIgnoreCase("Yes") || fragileAnswer.equalsIgnoreCase("No");
        boolean isPerishableValid = perishableAnswer.equalsIgnoreCase("Yes") || perishableAnswer.equalsIgnoreCase("No");
        boolean isExpressValid = expressAnswer.equalsIgnoreCase("Yes") || expressAnswer.equalsIgnoreCase("No");

        if (!isFragileValid || !isPerishableValid || !isExpressValid || distanceInKm < 0) {
            System.out.println("Invalid input. Answer Yes or No and enter distance of 0 or more.");
        } else {
            int priorityScore = 0;

            if(fragileAnswer.equalsIgnoreCase("Yes")){
                priorityScore = priorityScore + 40;
            }
            if(perishableAnswer.equalsIgnoreCase("Yes")){
                priorityScore = priorityScore + 50;
            }
            if(expressAnswer.equalsIgnoreCase("Yes")){
                priorityScore = priorityScore + 30;
            }
            if(distanceInKm < 200){
                priorityScore = priorityScore + 20;
            }
            String tier;
            if(priorityScore >= 80){
                tier = "Tier-1 Urgent";
            }else if(priorityScore >= 40){
                tier = "Tier-2 Fast";
            }else{
                tier = "Tier-3 Standard";
            }
            System.out.println("Priority Score:" + priorityScore + " | Tier: " + tier);
        }
}
}
