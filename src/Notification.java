import java.util.Date;

public class Notification {

    public String notificationId;
    public Date timestamp;
    private String status; // PENDING, DELIVERED, FAILED
    private String message;
    private CommunicationChannel channel;

    public Notification(String notificationId, Date timestamp) {
        this.notificationId = notificationId;
        this.timestamp = timestamp;
        this.status = "PENDING";
    }

    public void generate(String websiteUrl) {
        this.message = "Update detected on: " + websiteUrl;
        System.out.println("Generated: " + notificationId + ". " + message);
    }

    public void deliver() {
        if (channel == null) {
            System.out.println(notificationId + " has no channel set, cannot deliver.");
            this.status = "FAILED";
            return;
        }
        if (!channel.isAvailable()) {
            System.out.println("Channel not available for " + notificationId);
            this.status = "FAILED";
            return;
        }
        channel.send(this);
        this.status = "DELIVERED";
        System.out.println(notificationId + " delivered via " + channel.getChannelType());
    }

    public String getStatus() {
        return status;
    }

    public void retry() {
        if ("DELIVERED".equals(status)) {
            System.out.println(notificationId + " already delivered, no retry needed.");
            return;
        }
        System.out.println("Retrying delivery for " + notificationId + "...");
        this.status = "PENDING";
        deliver();
    }

    public void setChannel(CommunicationChannel channel) {
        this.channel = channel;
    }

    public String getMessage() {
        return message;
    }

    public String getNotificationId() {
        return notificationId;
    }

    public Date getTimestamp() {
        return timestamp;
    }
}