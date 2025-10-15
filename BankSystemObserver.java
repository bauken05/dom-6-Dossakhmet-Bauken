public class BankSystemObserver implements Observer {
    @Override
    public void update(String currency, double rate) {
        System.out.println("[Банковская система] " + currency + " теперь стоит " + rate);
    }
}
