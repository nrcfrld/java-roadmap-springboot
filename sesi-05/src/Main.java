public class Main {
    public static void main(String[] args) {
        CheckoutService checkoutService = new CheckoutService();

        checkoutService.checkout(new BankTransferService());
    }
}