package myThirdApp;


import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);


        System.out.print("Enter your height in meters (e.g. 1.75): ");
        float heightBielecki = input.nextFloat();

        System.out.print("Enter your weight in kilograms (e.g. 68.5): ");
        float weightBielecki = input.nextFloat();


        float bmi = weightBielecki / (float) Math.pow(heightBielecki, 2);

        System.out.printf("Your BMI: %.2f%n", bmi);


        if (bmi < 16.00) {
            System.out.println("Category: Starvation");
        } else if (bmi < 17.00) {
            System.out.println("Category: Emaciation");
        } else if (bmi < 18.50) {
            System.out.println("Category: Underweight");
        } else if (bmi < 23.00) {
            System.out.println("Category: Normal (low range)");
        } else if (bmi < 25.00) {
            System.out.println("Category: Normal (high range)");
        } else if (bmi < 27.50) {
            System.out.println("Category: Overweight (low range)");
        } else if (bmi < 30.00) {
            System.out.println("Category: Overweight (high range)");
        } else if (bmi < 35.00) {
            System.out.println("Category: 1st Degree Obesity");
        } else if (bmi < 40.00) {
            System.out.println("Category: 2nd Degree Obesity");
        } else {
            System.out.println("Category: 3rd Degree Obesity");
        }
    }
}
