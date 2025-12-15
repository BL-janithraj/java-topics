package day11_12;

import java.util.Scanner;

public class StockAccountTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StockAccount account = new StockAccount();

        account.buy("TCS", 100);
        account.buy("INFY", 50);
        account.buy("TCS", 20);

        account.sell("INFY", 10);
        account.sell("TCS", 200); // insufficient shares

        account.printReport();

        scanner.close();
    }
}

