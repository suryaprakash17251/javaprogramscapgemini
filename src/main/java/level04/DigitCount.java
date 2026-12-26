import java.util.Scanner;

class DigitCount {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get the number
        int number = input.nextInt();

        int originalNumber = number;
        int count = 0;

        // Handle zero separately
        if (number == 0) {
            count = 1;
        }

        // Count digits using while loop
        while (number != 0) {

            // Remove the last digit
            number /= 10;

            // Increment digit count
            count++;
        }

        // Display the result
        System.out.println("Number of digits in "
                + originalNumber + " is " + count);

        input.close();
    }
}