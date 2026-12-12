import java.util.Scanner;

/**
 * CodeAlpha Java Internship Project
 * Student Grade Management System
 *
 * Compile: javac StudentGrades.java
 * Run:     java StudentGrades
 */
public class StudentGrades {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== STUDENT GRADE MANAGEMENT SYSTEM =====");
        System.out.print("Enter number of students: ");

        int count;
        try {
            count = Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid whole number.");
            sc.close();
            return;
        }

        if (count <= 0) {
            System.out.println("Number of students must be greater than zero.");
            sc.close();
            return;
        }

        String[] names = new String[count];
        int[] marks = new int[count];
        int total = 0;
        int highest = -1;
        int lowest = 101;
        int highestIndex = 0;
        int lowestIndex = 0;

        for (int i = 0; i < count; i++) {
            System.out.println("\nStudent " + (i + 1));

            System.out.print("Enter student name: ");
            names[i] = sc.nextLine().trim();
            if (names[i].isEmpty()) {
                names[i] = "Student " + (i + 1);
            }

            int mark;
            while (true) {
                System.out.print("Enter marks (0-100): ");
                try {
                    mark = Integer.parseInt(sc.nextLine().trim());
                    if (mark >= 0 && mark <= 100) break;
                    System.out.println("Marks must be between 0 and 100.");
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid whole number.");
                }
            }

            marks[i] = mark;
            total += mark;

            if (mark > highest) {
                highest = mark;
                highestIndex = i;
            }
            if (mark < lowest) {
                lowest = mark;
                lowestIndex = i;
            }
        }

        double average = (double) total / count;

        System.out.println("\n========== STUDENT REPORT ==========");
        System.out.printf("%-5s %-22s %-8s %-10s%n",
                "No.", "Student Name", "Marks", "Grade");
        System.out.println("-----------------------------------------------");

        for (int i = 0; i < count; i++) {
            System.out.printf("%-5d %-22s %-8d %-10s%n",
                    i + 1, names[i], marks[i], getGrade(marks[i]));
        }

        System.out.println("-----------------------------------------------");
        System.out.printf("Class average : %.2f%n", average);
        System.out.println("Highest marks : " + highest + " (" +
                names[highestIndex] + ")");
        System.out.println("Lowest marks  : " + lowest + " (" +
                names[lowestIndex] + ")");
        System.out.println("Total students: " + count);

        sc.close();
    }

    private static String getGrade(int marks) {
        if (marks >= 90) return "A+";
        if (marks >= 80) return "A";
        if (marks >= 70) return "B";
        if (marks >= 60) return "C";
        if (marks >= 50) return "D";
        if (marks >= 40) return "E";
        return "F";
    }
}
