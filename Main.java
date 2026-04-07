public class Main {

    public static void main(String[] args) {
        Notification notification =
                NotificationFactory.create("email");

        notification.send("teste@email.com", "Olá mundo");
    }
}