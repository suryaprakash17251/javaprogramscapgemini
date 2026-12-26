import java.util.Scanner;

class EmployeeBonus {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get salary and years of service
        double salary = input.nextDouble();
        int yearsOfService = input.nextInt();

        double bonus = 0.0;
        double bonusPercentage = 5.0;

        // Check eligibility for bonus
        if (yearsOfService > 5) {
            bonus = salary * bonusPercentage / 100;
        }

        // Display bonus amount
        System.out.println("Bonus Amount: " + bonus);

        input.close();
    }
}