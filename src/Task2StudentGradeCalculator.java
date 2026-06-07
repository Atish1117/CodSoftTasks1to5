import java.util.Scanner;

public class Task2StudentGradeCalculator {
    public static void gradecalculator() {

        int total = 0;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no.of subjects: ");
        int subjs = sc.nextInt();

        for (int i = 1; i <= subjs; i++) {
            int marks;
            do {
                System.out.print("Enter marks of Subject " + i + " (0-100): ");
                marks = sc.nextInt();
                if (marks < 0 || marks > 100) {
                    System.out.println("Invalid! Marks must be between 0 and 100.");
                }
            } while (marks < 0 || marks > 100);
            total += marks;
        }

        double avg = (double) total / subjs;

        String grade;
        if (avg >= 90) {
            grade = "A+";
        } else if (avg >= 80) {
            grade = "A";
        } else if (avg >= 70) {
            grade = "B";
        } else if (avg >= 60) {
            grade = "C";
        } else if (avg >= 50) {
            grade = "D";
        } else {
            grade = "F";
        }

        System.out.println("Total Marks : " + total + "/" + (subjs * 100));
        System.out.println("Average     : " + String.format("%.2f", avg) + "%");
        System.out.println("Grade       : " + grade);
        sc.close();
    }
}