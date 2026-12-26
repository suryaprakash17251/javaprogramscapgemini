import java.util.Scanner;

class NaturalNumberSum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get the number
        int number = input.nextInt();

        // Check whether it is a natural number
        if (number > 0) {

            // Calculate sum using formula
            long sum = (long) number * (number + 1L) / 2;

            System.out.println("The sum of " + number
                    + " natural numbers is " + sum);
        } else {
            System.out.println("The number " + number
                    + " is not a natural number");
        }

        input.close();
    }
}