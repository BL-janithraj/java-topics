package day6;

public class MonthlyUtil {

    public static double monthlyPayment(double P, int Y, double R) {
        int n = Y * 12;                  // total number of monthly payments
        double r = R / (12 * 100.0);     // monthly interest rate in decimal

        double M = (P * r) / (1 - Math.pow(1 + r, -n));
        return M;
    }

    public static void main(String[] args) {
        if (args.length < 3) {
            System.out.println("Usage: java Util <Principal> <Years> <Rate>");
            return;
        }

        double P = Double.parseDouble(args[0]);
        int Y = Integer.parseInt(args[1]);
        double R = Double.parseDouble(args[2]);

        double monthly = monthlyPayment(P, Y, R);
        System.out.printf("Monthly Payment: %.2f\n", monthly);

    }
}
