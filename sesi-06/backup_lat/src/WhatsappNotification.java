public class WhatsappNotification extends Notification {
    public void sendWhatsapp(String message, String phoneNumber) {
        System.out.println("Sending whatsapp to " + phoneNumber + " with message: " + message);
        this.printLog(message);
    }
}
