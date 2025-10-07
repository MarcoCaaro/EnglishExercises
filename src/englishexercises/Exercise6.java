package englishexercises;


	import java.util.Scanner;

	public class Exercise6 {

	    public static void main(String[] args) {

	        // we create the Scanner
	        Scanner sc = new Scanner(System.in);

	        // Declare students as an int
	        int students;
	        // Declare team size as an int
	        int teamSize;
	        // Declare number of teams as an int
	        int numberOfTeams;
	        // Declare students left as an int
	        int studentsLeft;

	        // We print the program title
	        System.out.println("DIVIDERTEAM");

	        // We print for number of students
	        System.out.print("Please nter the number of students: ");
	        // We save the number of students in scanner
	        students = sc.nextInt();

	        // We print for team size
	        System.out.print("pleas enter the team size: ");
	        // We save team size
	        teamSize = sc.nextInt();

	        // Now we calculate number of teams
	        numberOfTeams = students / teamSize;

	        // then we alculate the number of students left
	        studentsLeft = students % teamSize;

	        // Print the number of teams
	        System.out.println("Number of teams: " + numberOfTeams);

	        // We print number of students left without a team
	        System.out.println("Number of students without a team: " + studentsLeft);

	        // We close the scanner
	        sc.close();
	    }
	}

