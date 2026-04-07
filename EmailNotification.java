public class EmailNotification implements Notification {
    public void send(String to, String message) {
        System.out.println("EMAIL -> " + to + ": " + message);
    }
}