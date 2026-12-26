import java.util.Scanner;

class RocketCountdownFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get countdown value
        int counter = input.nextInt();

        // Perform countdown using for loop
        for (int i = counter; i >= 1; i--) {
            System.out.println(i);
        }

        input.close();
    }
}