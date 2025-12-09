import javax.swing.*;

public class GPACalculator {

    public static void main(String[] args) {

        // Ask number of subjects
        String input = JOptionPane.showInputDialog(
                null,
                "Enter number of subjects:",
                "GPA Calculator",
                JOptionPane.QUESTION_MESSAGE
        );

        if (input == null) return; // User pressed Cancel

        int subjectCount = Integer.parseInt(input);

        double totalPoints = 0.0;
        int totalCredits = 0;
        int creditPerSubject = 3; // All subjects have 3 credits

        for (int i = 1; i <= subjectCount; i++) {

            String gradeInput = JOptionPane.showInputDialog(
                    null,
                    "Enter grade for subject " + i + " (A, B+, C, D, F):",
                    "Enter Grade",
                    JOptionPane.QUESTION_MESSAGE
            );

            if (gradeInput == null) return;

            gradeInput = gradeInput.toUpperCase();
            double gradeValue = convertGradeToPoint(gradeInput);

            if (gradeValue < 0) {
                JOptionPane.showMessageDialog(
                        null,
                        "Invalid grade! Please try again.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
                i--; // retry this subject
                continue;
            }

            double points = gradeValue * creditPerSubject;
            totalPoints += points;
            totalCredits += creditPerSubject;
        }

        // Calculate GPA
        if (totalCredits > 0) {

            double gpa = totalPoints / totalCredits;

            JOptionPane.showMessageDialog(
                    null,
                    "Total Points: " + totalPoints +
                            "\nTotal Credits: " + totalCredits +
                            "\n\nYour GPA: " + String.format("%.2f", gpa),
                    "GPA Result",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } else {
            JOptionPane.showMessageDialog(
                    null,
                    "No credits available for GPA calculation.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // Convert grade to point
    public static double convertGradeToPoint(String grade) {
        switch (grade) {
            case "A": return 4.0;
            case "A+": return 4.0;
            case "B+": return 3.5;
            case "B": return 3.0;
            case "C+": return 2.5;
            case "C": return 2.0;
            case "D+": return 1.5;
            case "D": return 1.0;
            case "F": return 0.0;
            default: return -1;
        }
    }
}
