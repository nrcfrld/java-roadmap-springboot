public class CheckoutService {
    private IPaymentMethod paymentMethod;

    public CheckoutService(IPaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public void checkout() {
        paymentMethod.pay();
    }

    public void checkoutWithDiscount(double discount){
        paymentMethod.pay();
    }

    public void checkoutWithVoucher(String voucherCode){
        paymentMethod.payWithVoucher(voucherCode);
    }
}
