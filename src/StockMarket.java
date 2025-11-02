import java.util.ArrayList;
import java.util.List;

public class StockMarket implements Subject {

    private final List<Observer> observers = new ArrayList<>();
    private double currentPrice;

    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(currentPrice);
        }
    }

    public void setPrice(double newPrice) {
        this.currentPrice = newPrice;
        notifyObservers();
    }
}
