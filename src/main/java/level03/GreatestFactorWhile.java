import java.util.Scanner;

class GreatestFactorWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get the number
        int number = input.nextInt();
        int greatestFactor = 1;

        if (number > 1) {
            int counter = number - 1;

            // Find greatest factor using while loop
            while (counter >= 1) {
                if (number % counter == 0) {
                    greatestFactor = counter;
                    break;
                }

                counter--;
            }

            // Display the greatest factor
            System.out.println("Greatest Factor: " + greatestFactor);
        } else {
            System.out.println("No positive proper factor");
        }

        input.close();
    }
}