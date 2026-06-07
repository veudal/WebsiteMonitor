import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WebsiteMonitor {

    private final Map<String, Observer> subscriberMap;
    private final List<Subscription> subscriptions;
    private int checkIntervalSeconds;
    private int notificationCounter;
    private ComparisonStrategy comparisonStrategy;

    public WebsiteMonitor(int checkIntervalSeconds, ComparisonStrategy comparisonStrategy) {
        this.subscriberMap = new HashMap<>();
        this.subscriptions = new ArrayList<>();
        this.checkIntervalSeconds = checkIntervalSeconds;
        this.notificationCounter = 0;
        this.comparisonStrategy = comparisonStrategy;
    }

    public void setComparisonStrategy(ComparisonStrategy strategy) {
        this.comparisonStrategy = strategy;
    }

    public void addObserver(Observer observer, List<Subscription> userSubscriptions) {
        for (Subscription sub : userSubscriptions) {
            if (!subscriberMap.containsKey(sub.getSubscriptionId()))
                subscriptions.add(sub);
            subscriberMap.put(sub.getSubscriptionId(), observer);
        }
    }

    public void removeObserver(String subscriptionId) {
        subscriberMap.remove(subscriptionId);
        subscriptions.removeIf(s -> s.getSubscriptionId().equals(subscriptionId));
    }

    public void addUser(User user) {
        addObserver(user, user.getSubscriptions());
    }

    private void notifyObserver(Subscription sub) {
        Observer observer = subscriberMap.get(sub.getSubscriptionId());
        if (observer == null) return;
        notificationCounter++;
        Notification notification = new Notification("NOTIF-" + notificationCounter, new Date());
        notification.generate(sub.getWebsiteUrl());
        observer.update(notification, sub);
    }

    public void checkForUpdates() {
        System.out.println("\nChecking for updates [strategy: " + comparisonStrategy.getStrategyName() + "]");
        for (Subscription sub : subscriptions) {
            if (!"ACTIVE".equals(sub.getStatus())) continue;
            System.out.println("Checking: " + sub.getWebsiteUrl());
            if (comparisonStrategy.hasChanged(sub.getWebsiteUrl())) {
                System.out.println("Change detected on: " + sub.getWebsiteUrl());
                notifyObserver(sub);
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

    public List<Subscription> getSubscriptions() {
        return subscriptions;
    }
}