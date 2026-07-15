public class BankTransferService implements IPaymentMethod {
    public void pay(){
        System.out.println("Paying with bank transfer");
    }

    public void payWithVoucher(String voucherCode) {
        System.out.println("Paying with bank transfer using voucher: " + voucherCode);
    }
}
