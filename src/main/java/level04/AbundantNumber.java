import java.util.Scanner;

class AbundantNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get the number
        int number = input.nextInt();

        long sum = 0;

        if (number > 0) {

            // Find and add proper factors
            for (int i = 1; i < number; i++) {
                if (number % i == 0) {
                    sum += i;
                }
            }

            // Display the sum of factors
            System.out.println("Sum of factors: " + sum);

            // Check whether it is an Abundant number
            if (sum > number) {
                System.out.println(number
                        + " is an Abundant Number");
            } else {
                System.out.println(number
                        + " is not an Abundant Number");
            }

        } else {
            System.out.println("Enter a positive integer");
        }

        input.close();
    }
}