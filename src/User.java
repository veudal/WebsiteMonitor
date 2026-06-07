import java.util.ArrayList;
import java.util.List;

public class User implements Observer {

    private String userId;
    private String email;
    private boolean loggedIn;
    private List<Subscription> subscriptions;
    private CommunicationChannel channel;

    public User(String userId, String email) {
        this.userId = userId;
        this.email = email;
        this.loggedIn = false;
        this.subscriptions = new ArrayList<>();
        this.channel = new EmailChannel(email);
    }

    public void register() {
        System.out.println("Registered: " + userId + " (" + email + ")");
    }

    public void login() {
        this.loggedIn = true;
        System.out.println("Logged in: " + userId);
    }

    public void addSubscription(Subscription sub) {
        subscriptions.add(sub);
        System.out.println(userId + " added subscription: " + sub.getSubscriptionId());
    }

    public void manageSubscriptions() {
        System.out.println(userId + "'s subscriptions:");
        for (Subscription s : subscriptions) {
            System.out.println(s.getSubscriptionId() + " \nURL: " + s.getWebsiteUrl() + "\nStatus: " + s.getStatus());
        }
    }

    public void cancelSubscription(String subscriptionId) {
        for (Subscription s : subscriptions) {
            if (s.getSubscriptionId().equals(subscriptionId)) {
                s.cancel();
                return;
            }
        }
        System.out.println("Subscription not found: " + subscriptionId);
    }

    @Override
    public void update(Notification notification, Subscription subscription) {
        notification.setChannel(channel);
        notification.deliver();
    }

    public List<Subscription> getSubscriptions() {
        return subscriptions;
    }

    public CommunicationChannel getChannel() {
        return channel;
    }

    public String getUserId() {
        return userId;
    }

    public String getEmail() {
        return email;
    }
}