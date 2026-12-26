import java.util.Scanner;

class StudentResultIndicator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int studentGrade = input.nextInt();

        if (studentGrade < 0 || studentGrade > 100) {
            System.out.println("Invalid Grade");
        } else if (studentGrade >= 50) {
            System.out.println("Passed");
        } else {
            System.out.println("Failed");
        }

        input.close();
    }
}