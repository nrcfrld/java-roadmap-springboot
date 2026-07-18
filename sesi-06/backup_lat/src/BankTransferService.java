public class BankTransferService implements IPaymentMethod {
    public void pay(double amount) {
        System.out.println("Paying " + amount + " using bank transfer.");
    }  
}
