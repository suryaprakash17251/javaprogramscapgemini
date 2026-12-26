import java.util.Scanner;

class FizzBuzzWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get the number
        int number = input.nextInt();

        // Check whether it is a positive integer
        if (number > 0) {
            int counter = 1;

            // Perform FizzBuzz using while loop
            while (counter <= number) {

                if (counter % 3 == 0 && counter % 5 == 0) {
                    System.out.println("FizzBuzz");
                } else if (counter % 3 == 0) {
                    System.out.println("Fizz");
                } else if (counter % 5 == 0) {
                    System.out.println("Buzz");
                } else {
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