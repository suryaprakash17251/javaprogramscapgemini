import java.util.Scanner;

class FactorsWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get the number
        int number = input.nextInt();

        // Check whether it is a positive integer
        if (number > 0) {
            int counter = 1;

            // Find factors using while loop
            while (counter < number) {
                if (number % counter == 0) {
                    System.out.println(counter);
                }

                counter++;
            }
        } else {
            System.out.println("Enter a positive integer");
        }

        input.close();
    }
}