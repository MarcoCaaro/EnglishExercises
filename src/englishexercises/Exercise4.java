package englishexercises;

import java.util.Scanner;

public class Exercise4 {

    public static void main(String[] args) {

        // We create Scanner
        Scanner sc = new Scanner(System.in);

        // We crate pounds as double
        double pounds;
        //  We crate kilos as double
        double kilos;

        // Display program title
        System.out.println("CONVERTER");

        // We print a value in pounds
        System.out.print("Enter a value in pounds: ");
        // We enter value in pounds
        pounds = sc.nextDouble();

        // We convert to kilos
        kilos = pounds / 2.2;

        // We display value in kilos
        System.out.println("So the value in kilos is: " + kilos);

        // We close the scanner
        sc.close();
    }
}