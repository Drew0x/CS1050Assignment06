[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/CeUiOwvh)
# Assignment-006
Implement the program describes by the UML and method descriptions below.

**UML Diagrams**

| StudentGradeReader                                                                          |
|-------------------------------------------------------------------------------------------------|
| `- studentNames: String[]` - Stores the names of the students.                                  |
| `- studentScores: int[][]` - A 2D array to store the scores of each student.                    |
| `- studentCount: int` - Tracks the number of students processed.                                |
|                                                                                                 |
| `+ StudentGradeReader(maxStudents: int, numScores: int)` - Initializes arrays for student names and scores. |
|                                                                                                 |
| `+ readFromFile(fileName: String): void` - Reads student data from a file and populates the arrays.  |
| `+ getStudentNames(): String[]` - Returns the array of student names.                          |
| `+ getStudentScores(): int[][]` - Returns the 2D array of student scores.                      |
| `+ getStudentCount(): int` - Returns the total number of students processed.     


**Method description:**

**StudentGradeReader:**  this is a constructor that initializes the size of the studentNamesandstudentScores` arrays.

**readFromFile:** this method reads student data from a specified text file. Each line in the file contains a student's name followed by their grades, separated by commas. The method processes this data to populate two arrays:

>•	studentNames for storing the names of students.

>•	studentScores for storing their grades in a 2D integer array.

**getStudentNames:** this is a method that returns the String[] of student names.

**getStudentScores:** this is a method that returns the int[][] array of scores.

**getStudentCount:** this is a method that returns the total number of students processed.
