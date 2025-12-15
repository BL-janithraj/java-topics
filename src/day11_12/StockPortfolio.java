package day11_12;

import java.util.ArrayList;
import java.util.List;

public class StockPortfolio {
    private List<Stock> stocks;

    public StockPortfolio() {
        stocks = new ArrayList<>();
    }

    public void addStock(Stock stock) {
        stocks.add(stock);
    }

    public double calculateTotalValue() {
        double total = 0;
        for (Stock stock : stocks) {
            total += stock.calculateStockValue();
        }
        return total;
    }

    public void printStockReport() {
        System.out.println("\n----- Stock Report -----");
        for (Stock stock : stocks) {
            System.out.println("Stock Name: " + stock.getStockName());
            System.out.println("Shares: " + stock.getNumberOfShares());
            System.out.println("Share Price: " + stock.getSharePrice());
            System.out.println("Stock Value: " + stock.calculateStockValue());
            System.out.println("-----------------------");
        }
        System.out.println("Total Portfolio Value: " + calculateTotalValue());
    }
}

