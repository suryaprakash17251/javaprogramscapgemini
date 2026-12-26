import java.util.Scanner;

class RocketCountdownWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get countdown value
        int counter = input.nextInt();

        // Perform countdown using while loop
        while (counter >= 1) {
            System.out.println(counter);
            counter--;
        }

        input.close();
    }
}