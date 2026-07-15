interface IPaymentMethod {
    void pay();
    void payWithVoucher(String voucherCode);
}