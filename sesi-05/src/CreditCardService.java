public class CreditCardService implements IPaymentMethod {
    public void pay(){
        System.out.println("Paying with credit card");
    }

    public void payWithVoucher(String voucherCode) {
        System.out.println("Paying with credit card using voucher: " + voucherCode);
    }
    
}
