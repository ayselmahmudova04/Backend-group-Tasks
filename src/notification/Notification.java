package notification;

public class Notification {
    public String recipient;
    public String message;

    public void send(){
        System.out.println("Notify");
    }

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }


}
