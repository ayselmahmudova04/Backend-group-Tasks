package notification;

public class EmailNotification extends Notification{
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public void send() {
        System.out.println("Message: "+ message + "\n" + " Recipient: " + recipient + "\n" + " Email has been sent");
    }
}
