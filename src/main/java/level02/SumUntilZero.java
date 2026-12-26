import java.util.Scanner;

class SumUntilZero {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Initialize total and get first number
        double total = 0.0;
        double number = input.nextDouble();

        // Continue until the user enters zero
        while (number != 0) {
            total += number;

            number = input.nextDouble();
        }

        // Display the total
        System.out.println("Total sum: " + total);

        input.close();
    }
}