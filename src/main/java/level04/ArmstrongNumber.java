import java.util.Scanner;

class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get the number
        int number = input.nextInt();

        int originalNumber = number;
        int sum = 0;

        // Extract each digit using while loop
        while (originalNumber != 0) {

            // Extract the last digit
            int digit = originalNumber % 10;

            // Add the cube of the digit
            sum += digit * digit * digit;

            // Remove the last digit
            originalNumber /= 10;
        }

        // Check Armstrong number
        if (number >= 0 && sum == number) {
            System.out.println(number + " is an Armstrong Number");
        } else {
            System.out.println(number + " is not an Armstrong Number");
        }

        input.close();
    }
}