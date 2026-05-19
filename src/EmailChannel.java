public class EmailChannel implements CommunicationChannel {

    private String emailAddress;

    public EmailChannel(String emailAddress) {
        this.emailAddress = emailAddress;
    }

    @Override
    public void send(Notification notification) {
        System.out.println("Sending notification " + notification.getNotificationId() + " to " + emailAddress + "\nStatus: " + notification.getStatus() + "\nTime: " + notification.getTimestamp());
    }

    @Override
    public String getChannelType() {
        return "EMAIL";
    }

    @Override
    public boolean isAvailable() {
        return emailAddress != null && !emailAddress.isEmpty();
    }
}