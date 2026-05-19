public class SMSChannel implements CommunicationChannel {
    private String phoneNumber;
    private boolean available;

    public SMSChannel(String phoneNumber) {
        this.phoneNumber = phoneNumber;
        this.available = true;
    }

    @Override
    public void send(Notification notification) {
        System.out.println("Sending notification " + notification.notificationId + " to " + phoneNumber);
        System.out.println("Notification sent successfully at " + notification.timestamp);
    }

    @Override
    public String getChannelType() {
        return "SMS";
    }

    @Override
    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}
