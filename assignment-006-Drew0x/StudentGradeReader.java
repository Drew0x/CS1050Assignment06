import java.util.Scanner;
import java.io.File;
import java.io.IOException;
import java.util.StringTokenizer;

public class StudentGradeReader {
	
	private String[] studentNames;
	private int[][] studentScores;
	private int studentCount;
	
	
	public StudentGradeReader(int maxStudents, int numScores) {
		studentNames = new String [maxStudents];
		studentScores = new int [maxStudents][numScores];
		studentCount = 0;
	}
	
	public void readFromFile(String fileName) throws IOException {
		File inputFile = new File("grades.txt");
		Scanner fileReader = new Scanner(inputFile);
		String anInputLine;
		while(fileReader.hasNext()) {
			anInputLine = fileReader.nextLine();
			//System.out.println("Test read a line: " + anInputLine);
			StringTokenizer tokens = new StringTokenizer(anInputLine, ",");
			studentNames[studentCount] = tokens.nextToken();
			for(int i = 0; i < studentScores[studentCount].length; i++) {
				studentScores[studentCount][i] = Integer.parseInt(tokens.nextToken());

			}
			studentCount++;
			
		}
		fileReader.close();		
	}
	
	
	public String[] getStudentNames(){
		return studentNames;
	}
	public int[][] getStudentScores() {
		return studentScores;
	}
	public int getStudentCount() {
		return studentCount;
	}
	
}

