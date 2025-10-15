import java.util.*;

public class CurrencyExchange implements Subject {
    private List<Observer> observers = new ArrayList<>();
    private Map<String, Double> rates = new HashMap<>();

    public void setRate(String currency, double rate) {
        rates.put(currency, rate);
        notifyObservers();
    }

    @Override
    public void attach(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void detach(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            for (Map.Entry<String, Double> rate : rates.entrySet()) {
                observer.update(rate.getKey(), rate.getValue());
            }
        }
    }
}
