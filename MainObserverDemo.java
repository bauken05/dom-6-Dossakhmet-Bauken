public class MainObserverDemo {
    public static void main(String[] args) {
        CurrencyExchange exchange = new CurrencyExchange();

        Observer mobile = new MobileAppObserver();
        Observer web = new WebAppObserver();
        Observer bank = new BankSystemObserver();

        exchange.attach(mobile);
        exchange.attach(web);
        exchange.attach(bank);

        exchange.setRate("USD", 475.25);
        exchange.setRate("EUR", 503.60);

        System.out.println("\n--- Удаляем веб-наблюдателя ---\n");
        exchange.detach(web);

        exchange.setRate("USD", 478.10);
    }
}
