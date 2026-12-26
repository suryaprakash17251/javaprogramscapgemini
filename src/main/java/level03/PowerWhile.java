import java.util.Scanner;

class PowerWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get number and power
        int number = input.nextInt();
        int power = input.nextInt();

        long result = 1;
        int counter = 0;

        // Validate the input
        if (number > 0 && power >= 0) {

            // Calculate power using while loop
            while (counter < power) {
                result *= number;
                counter++;
            }

            // Display the result
            System.out.println(number + " raised to "
                    + power + " is " + result);
        } else {
            System.out.println("Invalid Input");
        }

        input.close();
    }
}