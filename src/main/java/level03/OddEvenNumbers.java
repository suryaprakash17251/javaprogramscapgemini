import java.util.Scanner;

class OddEvenNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get the number from the user
        int number = input.nextInt();

        // Check whether it is a natural number
        if (number > 0) {
            for (int i = 1; i <= number; i++) {
                if (i % 2 == 0) {
                    System.out.println(i + " is an Even Number");
                } else {
                    System.out.println(i + " is an Odd Number");
                }
            }
        } else {
            System.out.println("Not a natural number");
        }

        input.close();
    }
}