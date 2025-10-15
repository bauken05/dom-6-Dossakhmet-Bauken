public class MobileAppObserver implements Observer {
    @Override
    public void update(String currency, double rate) {
        System.out.println("[Мобильное приложение] Новый курс " + currency + ": " + rate);
    }
}
