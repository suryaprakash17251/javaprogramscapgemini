import java.util.Scanner;

class BMICalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get weight in kg and height in cm
        double weight = input.nextDouble();
        double height = input.nextDouble();

        if (weight > 0 && height > 0) {

            // Convert height from cm to meters
            double heightInMeters = height / 100;

            // Calculate BMI
            double bmi = weight / (heightInMeters * heightInMeters);

            String status;

            // Determine weight status
            if (bmi < 18.5) {
                status = "Underweight";
            } else if (bmi < 25.0) {
                status = "Normal";
            } else if (bmi < 40.0) {
                status = "Overweight";
            } else {
                status = "Obese";
            }

            // Display BMI and status
            System.out.printf("BMI: %.2f%n", bmi);
            System.out.println("Weight Status: " + status);

        } else {
            System.out.println("Invalid weight or height");
        }

        input.close();
    }
}