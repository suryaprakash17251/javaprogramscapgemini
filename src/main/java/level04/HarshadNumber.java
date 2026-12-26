import java.util.Scanner;

class HarshadNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get the number
        int number = input.nextInt();

        int originalNumber = number;
        int sum = 0;

        if (number > 0) {

            // Calculate the sum of digits
            while (number != 0) {
                int digit = number % 10;

                sum += digit;

                number /= 10;
            }

            // Check whether it is a Harshad number
            if (originalNumber % sum == 0) {
                System.out.println(originalNumber
                        + " is a Harshad Number");
            } else {
                System.out.println(originalNumber
                        + " is not a Harshad Number");
            }

        } else {
            System.out.println("Enter a positive integer");
        }

        input.close();
    }
}