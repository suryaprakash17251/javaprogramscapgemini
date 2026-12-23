import java.util.Scanner;

public class programelement16 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int numberOfStudents = input.nextInt();

        long handshakes = (long) numberOfStudents *
                (numberOfStudents - 1) / 2;

        System.out.println("The maximum number of handshakes is " + handshakes);

        input.close();
    }
}