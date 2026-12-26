import java.util.Scanner;

class SumUntilNegative {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Initialize total
        double total = 0.0;

        // Infinite while loop
        while (true) {

            // Get the number
            double number = input.nextDouble();

            // Stop if number is zero or negative
            if (number <= 0) {
                break;
            }

            // Add number to total
            total += number;
        }

        // Display the total
        System.out.println("Total sum: " + total);

        input.close();
    }
}