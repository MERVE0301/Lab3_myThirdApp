package myThirdApp;


import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter coefficient a: ");
        double a = input.nextDouble();

        System.out.print("Enter coefficient b: ");
        double b = input.nextDouble();

        System.out.print("Enter coefficient c: ");
        double c = input.nextDouble();


        if (a == 0) {
            System.out.println("This is not a quadratic equation (a cannot be 0).");
            return;
        }


        double delta = Math.pow(b, 2) - 4 * a * c;

        int caseSelector;
        if (delta < 0) {
            caseSelector = 0;
        } else if (delta == 0) {
            caseSelector = 1;
        } else {
            caseSelector = 2;
        }


        switch (caseSelector) {
            case 0:
                System.out.println("No real roots. Delta = " + String.format("%.2f", delta));
                break;

            case 1:
                double x = -b / (2 * a);
                System.out.printf("One root (x1 = x2): %.2f%n", x);
                break;

            case 2:
                double x1 = (-b + Math.sqrt(delta)) / (2 * a);
                double x2 = (-b - Math.sqrt(delta)) / (2 * a);
                System.out.printf("Two roots:%n x1 = %.2f%n x2 = %.2f%n", x1, x2);
                break;

            default:
                System.out.println("Unexpected error occurred.");
                break;
        }

        input.close();
    }
}

