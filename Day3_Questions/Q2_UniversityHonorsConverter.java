package Day3_Questions;

import java.util.Scanner;

public class Q2_UniversityHonorsConverter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Subject 1 marks: ");
        double firstSubjectMarks = scanner.nextDouble();
        System.out.print("Subject 2 marks: ");
        double secondSubjectMarks = scanner.nextDouble();
        System.out.print("Subject 3 marks: ");
        double thirdSubjectMarks = scanner.nextDouble();

        if (firstSubjectMarks < 0 || firstSubjectMarks > 100
                || secondSubjectMarks < 0 || secondSubjectMarks > 100
                || thirdSubjectMarks < 0 || thirdSubjectMarks > 100) {
            System.out.println("Invalid marks. Enter marks between 0 and 100.");
        } else {
            double percentage = (firstSubjectMarks + secondSubjectMarks + thirdSubjectMarks) / 3.0;
            double tenPointScore = percentage / 10.0;
            String standing;

            if (firstSubjectMarks < 40 || secondSubjectMarks < 40 || thirdSubjectMarks < 40) {
                standing = "Fail";
            } else if (tenPointScore >= 8.5 && firstSubjectMarks >= 50
                    && secondSubjectMarks >= 50 && thirdSubjectMarks >= 50) {
                standing = "First Division with Distinction";
            } else if (tenPointScore >= 6.0) {
                standing = "First Division";
            } else if (tenPointScore >= 4.0) {
                standing = "Pass";
            } else {
                standing = "Fail";
            }

            System.out.printf("Percentage: %.2f%% | Score: %.2f/10 | Standing: %s%n",
percentage, tenPointScore, standing);
        }
      }
}
