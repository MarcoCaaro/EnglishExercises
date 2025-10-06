package englishexercises;

import java.util.Scanner;

public class Exercise3 {

    public static void main(String[] args) {

        // We create Scanner
        Scanner sc = new Scanner(System.in);

        // We create length as double
        double length;
        // We create height as double
        double height;
        // We create area as double
        double area;
        // create perimeter as double
        double perimeter;

        // we display program title
        System.out.println("EXCERCISE OF THE REACTANGLE AREA AND PERIMETER");

        // we display the prompt for length
        System.out.print("Please enter the length of the rectangle: ");
        // we dave length
        length = sc.nextDouble();

        // we display the prompt for height
        System.out.print("Please enter the height of the rectangle: ");
        // we save height
        height = sc.nextDouble();

        // we calculate area
        area = length * height;
        // we calculate perimeter
        perimeter = 2 * (length + height);

        // Display area
        System.out.println("So, the area of the rectangle is: " + area);
        // Display perimeter
        System.out.println("And the perimeter of the rectangle is: " + perimeter);

        // Close the scanner
        sc.close();
    }
}