public class CheckoutService {
    public void checkout(IPaymentMethod paymentMethod) {
        paymentMethod.pay();
    }
}
