package day11_12;

import java.time.LocalDateTime;

public class CompanyShares {
    private String stockSymbol;
    private int numberOfShares;
    private LocalDateTime dateTime;

    public CompanyShares(String stockSymbol, int numberOfShares) {
        this.stockSymbol = stockSymbol;
        this.numberOfShares = numberOfShares;
        this.dateTime = LocalDateTime.now();
    }

    public String getStockSymbol() {
        return stockSymbol;
    }

    public int getNumberOfShares() {
        return numberOfShares;
    }

    public void addShares(int shares) {
        numberOfShares += shares;
        dateTime = LocalDateTime.now();
    }

    public boolean removeShares(int shares) {
        if (shares <= numberOfShares) {
            numberOfShares -= shares;
            dateTime = LocalDateTime.now();
            return true;
        }
        return false;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }
}

