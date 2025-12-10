package day6;

public class Util {
    public static int dayOfWeek(int m, int d, int y) {
        int y0 = y - (14 - m) / 12;
        int x = y0 + y0 / 4 - y0 / 100 + y0 / 400;
        int m0 = m + 12 * ((14 - m) / 12) - 2;
        int d0 = (d + x + (31 * m0) / 12) % 7;
        return d0;
    }

    // Optional: helper method to print the day as text
    public static String dayOfWeekText(int day) {
        String[] days = {"Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"};
        return days[day];
    }
    public static void main(String[] args) {
        if (args.length < 3) {
            System.out.println("Usage: java Util <month> <day> <year>");
            return;
        }

        int m = Integer.parseInt(args[0]);
        int d = Integer.parseInt(args[1]);
        int y = Integer.parseInt(args[2]);

        int dayNum = dayOfWeek(m, d, y);
        System.out.println("Day number: " + dayNum);
        System.out.println("Day name: " + dayOfWeekText(dayNum));
    }
}
