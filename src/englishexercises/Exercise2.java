package englishexercises;

import java.util.Scanner;

public class Exercise2 {

	public static void main(String[] args) {

        // we create Scanner
        Scanner sc = new Scanner(System.in);
		
		// we create the age as a int
        int age;
        // we create the year also as a int
        int actualyear;

        // Display program title
        System.out.println("THE BIRTH YEAR CALCULATOR");

        // We print the age
        System.out.print("Please enter your age: ");
        // We save age
        age = sc.nextInt();

        // Display prompt for actual year
        System.out.print("Now enter the current year: ");
        // Save current year
        actualyear = sc.nextInt();

        // Calculate birth year
        actualyear -= age;

        // Display birth year
        System.out.println("You were born in: " + actualyear);
        // We close the scanner
        sc.close();

	}

}