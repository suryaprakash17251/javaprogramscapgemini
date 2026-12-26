import java.util.Scanner;

class MultiplesFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get the number
        int number = input.nextInt();

        // Validate the number
        if (number > 0 && number < 100) {

            // Find multiples in descending order
            for (int i = 99; i >= 1; i--) {
                if (i % number == 0) {
                    System.out.println(i);
                    continue;
                }
            }
        } else {
            System.out.println("Enter a number between 1 and 99");
        }

        input.close();
    }
}