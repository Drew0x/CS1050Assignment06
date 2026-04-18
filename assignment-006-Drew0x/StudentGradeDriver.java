import java.io.IOException;

public class StudentGradeDriver  {
    public static void main(String[] args) throws IOException {
        // Maximum number of students and number of scores
        final int MAX_STUDENTS = 100;
        final int NUM_SCORES = 7; // Number of scores per student

        // Create an instance of the worker class
        StudentGradeReader gradeReader = new StudentGradeReader(MAX_STUDENTS, NUM_SCORES);

        // Read data from file
        String fileName = "grades.txt"; // Ensure this file exists in your working directory
        gradeReader.readFromFile(fileName);

        // Get students and their data
        String[] studentNames = gradeReader.getStudentNames();
        int[][] studentScores = gradeReader.getStudentScores();
        int studentCount = gradeReader.getStudentCount();

        // Display the students and their scores
        System.out.println("Students and their grades:");
        for (int i = 0; i < studentCount; i++) {
            // Display the student's name
            System.out.print(studentNames[i] + " -> ");

            // Display the grades
            for (int j = 0; j < NUM_SCORES; j++) {
                System.out.print(studentScores[i][j]);
                if (j < NUM_SCORES - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println();
        }
    }
}

