class SpringSeason {
    public static void main(String[] args) {

        // Check whether two arguments are provided
        if (args.length != 2) {
            System.out.println("Enter month and day");
            return;
        }

        // Get month and day from command line
        int month = Integer.parseInt(args[0]);
        int day = Integer.parseInt(args[1]);

        // Check whether the date falls in spring season
        if ((month == 3 && day >= 20 && day <= 31) ||
            (month == 4 && day >= 1 && day <= 30) ||
            (month == 5 && day >= 1 && day <= 31) ||
            (month == 6 && day >= 1 && day <= 20)) {

            System.out.println("Its a Spring Season");
        } else {
            System.out.println("Not a Spring Season");
        }
    }
}