package ucll.softwareCraftsmanshipExercises.StockExercise;

import java.util.ArrayList;
import java.util.List;

public class ConcreteStock implements Stock {
    private String stockSymbol;
    private double price;
    private List<Investor> investors;

    public ConcreteStock(String stockSymbol, double initialPrice) {
        this.stockSymbol = stockSymbol;
        this.price = initialPrice;
        this.investors = new ArrayList<>();
    }

    @Override
    public void addInvestor(Investor investor) {
        System.out.println(investor + " has subscribed to " + stockSymbol);
        this.investors.add(investor);
    }

    @Override
    public void removeInvestor(Investor investor) {
        System.out.println((investor + " has unsubscribed from " + stockSymbol));
        this.investors.remove(investor);
    }

    @Override
    public void notifyInvestors() {
        System.err.println("Notifying investors of " + stockSymbol + " price change to $" + price);
        for (Investor investor : investors) {
            investor.update(stockSymbol, price);
        }
    }

    public void setPrice(double newPrice) {
        this.price = newPrice;
        notifyInvestors();
    }

    public double getPrice() {
        return price;
    }

    public String getStockSymbol() {
        return stockSymbol;
    }
}