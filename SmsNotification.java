public class SmsNotification implements Notification {
    public void send(String to, String message) {
        System.out.println("SMS -> " + to + ": " + message);
    }
}