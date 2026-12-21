/*
5. Three-Factor Loan Approval Risk Tier Screener
Scenario
At ApexCredit Bank, credit officers review three applicant numbers before quoting interest rates: credit score (0-900), annual income, and monthly debt-to-income percentage. Approval rules: score < 600 is Rejected; score 600-749 with debt <= 35% and income >= Rs 400000 is 'Approved (Standard 11.5%)'; score >= 750 with debt <= 40% is 'Approved (Prime 9.0%)'; all other combinations require 'Manual Review'.
Screen an applicant with score 780, income Rs 900000, and debt ratio 32%.
1. Priority Screening: Reject < 600 first; check Prime >= 750 with debt <= 40%; check Standard 600-749 with debt <= 35% and income >= 400000; else Manual Review.
2. Verdict: Print full decision label.
Problem Requirement
Classify a loan application into Prime, Standard, Manual Review, or Rejected using three financial measures.
Sample Input


Credit Score: 780 | Annual Income: Rs 900000 | Debt Ratio: 32%
Sample Output


Loan Decision: Approved (Prime 9.0%)
 */

package Day2_Questions;
import java.util.Scanner;
public class Q1_LoanApprovalScreener {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Credit Score: ");
        int score = sc.nextInt();

        System.out.print("Enter Annual Income: ");
        double income = sc.nextDouble();

        System.out.print("Enter Debt Ratio: ");
        double debt = sc.nextDouble();

        String decision;

        // Priority 1: Rejection
        if (score < 600) {
            decision = "Rejected";
        }
        // Priority 2: Prime approval
        else if (score >= 750 && debt <= 40) {
            decision = "Approved (Prime 9.0%)";
        }
        // Priority 3: Standard approval
        else if (score >= 600 && score <= 749
                && debt <= 35 && income >= 400000) {
            decision = "Approved (Standard 11.5%)";
        }
        // Otherwise
        else {
            decision = "Manual Review";
        }

        System.out.println("Loan Decision: " + decision);

    }
}