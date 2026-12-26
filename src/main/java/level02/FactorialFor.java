import java.util.Scanner;

class FactorialFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get the number
        int number = input.nextInt();

        // Check whether the number is valid
        if (number >= 0 && number <= 20) {

            long factorial = 1;

            // Calculate factorial using for loop
            for (int i = 1; i <= number; i++) {
                factorial *= i;
            }

            // Display the factorial
            System.out.println("Factorial of " + number
                    + " is " + factorial);

        } else {
            System.out.println("Enter a number between 0 and 20");
        }

        input.close();
    }
}