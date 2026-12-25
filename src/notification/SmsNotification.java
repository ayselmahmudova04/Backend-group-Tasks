package notification;

public class SmsNotification  extends  Notification{


    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public void send() {

        System.out.println("Message: " + message + "\n" + " Recipient: " + recipient + "\n" + " Sms has been sent");
    }
}
