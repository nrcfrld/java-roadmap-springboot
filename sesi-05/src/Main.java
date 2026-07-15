import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        CheckoutService checkoutService = new CheckoutService(new CreditCardService());
        checkoutService.checkout();
        checkoutService.checkoutWithDiscount(0);
        checkoutService.checkoutWithVoucher("VOUCHER123");


        // HashMap
        Map<String, IPaymentMethod> paymentMethods = new HashMap<>();

        paymentMethods.put("credit_card", new CreditCardService());
        paymentMethods.put("e_wallet", new EWalletService());
        paymentMethods.put("bank_transfer", new BankTransferService());

        for (Map.Entry<String, IPaymentMethod> entry : paymentMethods.entrySet()) {
            System.out.println("Payment method: " + entry.getKey());
            entry.getValue().pay();
            entry.getValue().payWithVoucher("VOUCHER456");
        }
    }
}