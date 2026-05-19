import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Random;

public class WebsiteMonitor {

    private List<Subscription> subscriptions;
    private List<User> users;
    private int checkIntervalSeconds;
    private int notificationCounter;

    public WebsiteMonitor(int checkIntervalSeconds) {
        this.subscriptions = new ArrayList<>();
        this.users = new ArrayList<>();
        this.checkIntervalSeconds = checkIntervalSeconds;
        this.notificationCounter = 0;
    }

    public void addUser(User user) {
        users.add(user);
        for (Subscription sub : user.getSubscriptions()) {
            if (!subscriptions.contains(sub)) {
                subscriptions.add(sub);
            }
        }
    }

    public void checkForUpdates() {
        System.out.println("\nChecking for updates across " + subscriptions.size() + " subscription(s)...");
        for (Subscription sub : subscriptions) {
            if (!"ACTIVE".equals(sub.getStatus())) continue;
            System.out.println("Checking: " + sub.getWebsiteUrl());
            if (detectChange()) {
                triggerNotification(sub);
            } else {
                System.out.println("No change detected on: " + sub.getWebsiteUrl());
            }
        }
    }

    public void scheduleChecks(int times) {
        System.out.println("\nScheduling " + times + " check(s) every " + checkIntervalSeconds + "s");
        for (int i = 0; i < times; i++) {
            System.out.println("\nCheck #" + i);
            checkForUpdates();
        }
    }

    public boolean detectChange() {
        // Mockup for detecting a change
        return new Random().nextDouble() < 0.3;
    }

    public void triggerNotification(Subscription sub) {
        System.out.println("Change detected on: " + sub.getWebsiteUrl() + "\nSending notification...");
        notificationCounter++;
        String notifId = "NOTIF-" + notificationCounter;
        Notification notification = new Notification(notifId, new Date());
        notification.generate(sub.getWebsiteUrl());

        // Find the user that owns this subscription and use their channel
        for (User user : users) {
            for (Subscription s : user.getSubscriptions()) {
                if (s.getSubscriptionId().equals(sub.getSubscriptionId())) {
                    notification.setChannel(user.getChannel());
                    notification.deliver();

                    if (!"DELIVERED".equals(notification.getStatus())) {
                        notification.retry();
                    }
                    return;
                }
            }
        }
    }

    public List<Subscription> getSubscriptions() {
        return subscriptions;
    }
}