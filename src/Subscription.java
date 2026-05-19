public class Subscription {

    private String subscriptionId;
    private String websiteUrl;
    private String status; // ACTIVE or CANCELLED
    private NotificationPreference preference;

    public Subscription(String subscriptionId, String websiteUrl, String status) {
        this.subscriptionId = subscriptionId;
        this.websiteUrl = websiteUrl;
        this.status = status;
    }

    public void subscribe(String url) {
        this.websiteUrl = url;
        this.status = "ACTIVE";
        System.out.println(subscriptionId + " subscribed to: " + websiteUrl);
    }

    public void modify(NotificationPreference pref) {
        if (pref.validate()) {
            this.preference = pref;
            System.out.println(subscriptionId + " preferences updated: " + pref.getPreferences());
        } else {
            System.out.println("Could not update preferences — validation failed.");
        }
    }

    public void cancel() {
        this.status = "CANCELLED";
        System.out.println(subscriptionId + " cancelled.");
    }

    public String getStatus() {
        return status;
    }

    public String getSubscriptionId() {
        return subscriptionId;
    }

    public String getWebsiteUrl() {
        return websiteUrl;
    }

    public NotificationPreference getPreference() {
        return preference;
    }
}