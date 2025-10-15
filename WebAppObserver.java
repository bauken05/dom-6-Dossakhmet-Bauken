public class WebAppObserver implements Observer {
    @Override
    public void update(String currency, double rate) {
        System.out.println("[Веб-сайт] Курс " + currency + " обновлен: " + rate);
    }
}
