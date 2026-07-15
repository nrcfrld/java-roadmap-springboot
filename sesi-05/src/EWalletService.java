public class EWalletService implements IPaymentMethod {
    public void pay(){
        System.out.println("Paying with e-wallet");
    }

    public void payWithVoucher(String voucherCode) {
        System.out.println("Paying with e-wallet using voucher: " + voucherCode);
    }
}
