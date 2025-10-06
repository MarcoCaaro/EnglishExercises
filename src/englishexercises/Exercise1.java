package englishexercises;

import java.util.Scanner;

public class Exercise1 {

	public static void main(String[] args) {
		
        // We create the Scanner
        Scanner sc = new Scanner(System.in);
        
        // We define price as double
        double price;
        // We define taxes as double
        double taxes;
        
		// Display program's title
        System.out.println("THE PRICE CALCULATOR");

        // Display prompt for the price
        System.out.print("Please enter the price: ");
        // Save price
        price = sc.nextDouble();

        // Display prompt for taxes
        System.out.print("Now enter the tax percentage: ");
        // Save tax
        taxes = sc.nextDouble();

        // Calculate the new price
        price *= (1 + taxes / 100);

        // Display new price
        System.out.println("Our final price is: " + price);

        // We close the scanner
        sc.close();
	}

}