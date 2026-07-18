public class Notification {
    public String appName = "Example Notification App";

    public void printLogWarning(String message) {
        System.out.println("\u001B[33m [LOG] " + appName + " : " + message + "\u001B[0m");
    }

    public void printLog(String message) {
        System.out.println("\u001B[32m [LOG] " + appName + " : " + message + "\u001B[0m");
    }

    public void printLogError(String message) {
        System.out.println("1");
        System.out.println("\u001B[31m [LOG] " + appName + " : " + message + "\u001B[0m");
    }

    public void printLogError(String message, String hello) {
        System.out.println("2");
        System.out.println("\u001B[31m [LOG] " + appName + " : " + message + "\u001B[0m");
    }
}
