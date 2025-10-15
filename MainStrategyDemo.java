import java.util.Scanner;

public class MainStrategyDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PaymentContext context = new PaymentContext();

        System.out.println("Выберите способ оплаты:");
        System.out.println("1 - Банковская карта");
        System.out.println("2 - PayPal");
        System.out.println("3 - Криптовалюта");
        System.out.print("Ваш выбор: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                context.setPaymentStrategy(new CreditCardPayment());
                break;
            case 2:
                context.setPaymentStrategy(new PayPalPayment());
                break;
            case 3:
                context.setPaymentStrategy(new CryptoPayment());
                break;
            default:
                System.out.println("Неверный выбор!");
                return;
        }

        System.out.print("Введите сумму оплаты: ");
        double amount = sc.nextDouble();
        context.executePayment(amount);
    }
}
