import java.util.Scanner;

class GreatestFactorFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get the number
        int number = input.nextInt();
        int greatestFactor = 1;

        if (number > 1) {

            // Search for factors in descending order
            for (int i = number - 1; i >= 1; i--) {
                if (number % i == 0) {
                    greatestFactor = i;
                    break;
                }
            }

            // Display the greatest factor
            System.out.println("Greatest Factor: " + greatestFactor);
        } else {
            System.out.println("No positive proper factor");
        }

        input.close();
    }
}