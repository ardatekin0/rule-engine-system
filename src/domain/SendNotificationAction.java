package domain;

public class SendNotificationAction implements Action {

    private final String notification;

    public SendNotificationAction(String notification) {
        this.notification = notification;
    }

    @Override
    public void execute(Event event) {
        System.out.println("Sending notification to user: " + event.getData().get("userId"));
        System.out.println("Notification : " + notification);
    }
}
