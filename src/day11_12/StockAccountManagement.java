package day11_12;
import java.util.Scanner;

public class StockAccountManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StockPortfolio portfolio = new StockPortfolio();

        System.out.print("Enter number of stocks: ");
        int n = scanner.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for stock " + (i + 1));

            System.out.print("Stock Name: ");
            String name = scanner.next();

            System.out.print("Number of Shares: ");
            int shares = scanner.nextInt();

            System.out.print("Share Price: ");
            double price = scanner.nextDouble();

            Stock stock = new Stock(name, shares, price);
            portfolio.addStock(stock);
        }

        portfolio.printStockReport();
        scanner.close();
    }
}

