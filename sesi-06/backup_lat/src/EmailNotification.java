public class EmailNotification extends Notification implements INotification, ILog {
    public void sendEmail(String message, String email) {
        System.out.println("Sending email to " + email + " with message: " + message);

        this.printLogError(message, "500");
    }

    public void sendNotification(String message, String recipient) {
        this.sendEmail(message, recipient);
    }

    public void log(String message) {
        this.printLogWarning(message);
    }

    // Overloading
    public void printLogError(String message, Integer errorCode) {
        System.out.println("3");
        System.out.println("\u001B[31m [LOG] " + appName + " : " + message + " | Error Code: " + errorCode + "\u001B[0m");
    }
}
