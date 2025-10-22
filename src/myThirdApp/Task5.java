package myThirdApp;




public class Task5 {
    public static void main(String[] args) {

        int count = 0;
        int min = 100;
        int max = 1;


        while (count < 10) {
            int randomNumber = (int) (Math.random() * 100 + 1);
            System.out.println("Generated number " + (count + 1) + ": " + randomNumber);

            if (randomNumber > max) {
                max = randomNumber;
            }
            if (randomNumber < min) {
                min = randomNumber;
            }

            count++;
        }


        System.out.println("\nThe smallest number is: " + min);
        System.out.println("The biggest number is: " + max);
    }
}

