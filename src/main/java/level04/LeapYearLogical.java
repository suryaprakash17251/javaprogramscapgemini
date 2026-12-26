import java.util.Scanner;

class LeapYearLogical {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get the year
        int year = input.nextInt();

        // Validate the year
        if (year < 1582) {
            System.out.println("Invalid Year");
        } else {
            // Check leap year using a single condition
            if ((year % 4 == 0 && year % 100 != 0)
                    || year % 400 == 0) {
                System.out.println(year + " is a Leap Year");
            } else {
                System.out.println(year + " is not a Leap Year");
            }
        }

        input.close();
    }
}