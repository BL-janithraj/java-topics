package day5;

public class Distance {
    public static void main(String[] args) {

        // Check if two command-line arguments are provided
        if (args.length != 2) {
            System.out.println("Usage: java Distance <x> <y>");
            return;
        }

        try {
            // Parse command-line arguments as integers
            int x = Integer.parseInt(args[0]);
            int y = Integer.parseInt(args[1]);

            // Calculate Euclidean distance using Math.pow and Math.sqrt
            double distance = Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));

            System.out.println("Distance from (" + x + ", " + y + ") to origin (0,0) is: " + distance);

        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Please enter integers for x and y.");
        }
    }
}
