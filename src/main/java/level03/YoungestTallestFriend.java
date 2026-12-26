import java.util.Scanner;

class YoungestTallestFriend {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get ages of three friends
        int amarAge = input.nextInt();
        int akbarAge = input.nextInt();
        int anthonyAge = input.nextInt();

        // Get heights of three friends
        double amarHeight = input.nextDouble();
        double akbarHeight = input.nextDouble();
        double anthonyHeight = input.nextDouble();

        // Find the youngest friend
        if (amarAge <= akbarAge && amarAge <= anthonyAge) {
            System.out.println("Youngest Friend: Amar");
        }

        if (akbarAge <= amarAge && akbarAge <= anthonyAge) {
            System.out.println("Youngest Friend: Akbar");
        }

        if (anthonyAge <= amarAge && anthonyAge <= akbarAge) {
            System.out.println("Youngest Friend: Anthony");
        }

        // Find the tallest friend
        if (amarHeight >= akbarHeight && amarHeight >= anthonyHeight) {
            System.out.println("Tallest Friend: Amar");
        }

        if (akbarHeight >= amarHeight && akbarHeight >= anthonyHeight) {
            System.out.println("Tallest Friend: Akbar");
        }

        if (anthonyHeight >= amarHeight && anthonyHeight >= akbarHeight) {
            System.out.println("Tallest Friend: Anthony");
        }

        input.close();
    }
}