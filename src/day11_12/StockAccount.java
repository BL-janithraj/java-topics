package day11_12;
import java.util.ArrayList;
import java.util.List;

public class StockAccount {

    private List<CompanyShares> companySharesList;

    public StockAccount() {
        companySharesList = new ArrayList<>();
    }

    // Buy shares
    public void buy(String stockSymbol, int shares) {
        for (CompanyShares cs : companySharesList) {
            if (cs.getStockSymbol().equalsIgnoreCase(stockSymbol)) {
                cs.addShares(shares);
                System.out.println("Bought additional shares of " + stockSymbol);
                return;
            }
        }

        // Stock not found, create new
        CompanyShares newShares = new CompanyShares(stockSymbol, shares);
        companySharesList.add(newShares);
        System.out.println("Bought new stock: " + stockSymbol);
    }

    // Sell shares
    public void sell(String stockSymbol, int shares) {
        for (CompanyShares cs : companySharesList) {
            if (cs.getStockSymbol().equalsIgnoreCase(stockSymbol)) {
                if (cs.removeShares(shares)) {
                    System.out.println("Sold shares of " + stockSymbol);
                } else {
                    System.out.println("Not enough shares to sell.");
                }
                return;
            }
        }
        System.out.println("Stock not found.");
    }

    // Print report
    public void printReport() {
        System.out.println("\n---- Stock Account Report ----");
        for (CompanyShares cs : companySharesList) {
            System.out.println("Stock Symbol : " + cs.getStockSymbol());
            System.out.println("Shares       : " + cs.getNumberOfShares());
            System.out.println("Last Updated : " + cs.getDateTime());
            System.out.println("------------------------------");
        }
    }
}

