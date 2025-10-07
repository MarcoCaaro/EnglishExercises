package englishexercises;

import java.util.Scanner;

public class Exercise5 {

    public static void main(String[] args) {

        // Create Scanner
        Scanner sc = new Scanner(System.in);

        // We declare weight as double
        double weight;
        // We declare bmi as double
        double bmi;
        // We declare height as double
        double height;

        // We display program title
        System.out.println("BMI CALCULATOR");

        // We print the weight
        System.out.print("Enter your weight in kilograms: ");
        // We save the weight in scanner
        weight = sc.nextDouble();

        // We print the height
        System.out.print("Enter your height in meters: ");
        // We save the height
        height = sc.nextDouble();

        // We calculate BMI
        bmi = weight / (height * height);

        // We display BMI
        System.out.println("Your BMI is: " + bmi);

        // We close the scanner
        sc.close();
    }
}