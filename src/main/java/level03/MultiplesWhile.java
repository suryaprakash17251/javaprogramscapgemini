import java.util.Scanner;

class MultiplesWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get the number
        int number = input.nextInt();

        // Validate the number
        if (number > 0 && number < 100) {
            int counter = 99;

            // Find multiples using while loop
            while (counter >= 1) {
                if (counter % number == 0) {
                    System.out.println(counter);
                    counter--;
                    continue;
                }

                counter--;
            }
        } else {
            System.out.println("Enter a number between 1 and 99");
        }

        input.close();
    }
}