import java.util.Scanner;

class StudentResult {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int marks = input.nextInt();

        if (marks >= 50) {
            System.out.println("Passed");
        }

        input.close();
    }
}