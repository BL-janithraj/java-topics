package day5;

public class WindChill {
    public static void main(String[] args) {

        // Check if two command-line arguments are provided
        if (args.length != 2) {
            System.out.println("Usage: java WindChill <temperature in F> <wind speed in mph>");
            return;
        }

        try {
            // Parse command-line arguments as double
            double t = Double.parseDouble(args[0]);
            double v = Double.parseDouble(args[1]);

            // Validate the input ranges
            if (Math.abs(t) > 50) {
                System.out.println("Temperature t must be less than or equal to 50 in absolute value.");
                return;
            }
            if (v < 3 || v > 120) {
                System.out.println("Wind speed v must be between 3 and 120 mph.");
                return;
            }

            // Compute Wind Chill using the formula
            double windChill = 35.74 + 0.6215 * t
                    + (0.4275 * t - 35.75) * Math.pow(v, 0.16);

            System.out.println("For temperature t = " + t + "F and wind speed v = " + v + " mph:");
            System.out.println("Wind Chill = " + windChill);

        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Please enter numeric values for temperature and wind speed.");
        }
    }
}
