void main() {
    User firstUser = new User("user-1", "example@email.com");
    firstUser.register();
    firstUser.login();

    Subscription sub1 = new Subscription("sub-1", "https://example.com/", "ACTIVE");
    sub1.subscribe("https://example.com/news");
    sub1.modify(new NotificationPreference("INSTANT", "EMAIL"));

    Subscription sub2 = new Subscription("sub-2", "https://shop.example.com/", "ACTIVE");
    sub2.subscribe("https://shop.example.com/");
    sub2.modify(new NotificationPreference("WEEKLY", "EMAIL"));

    firstUser.addSubscription(sub1);
    firstUser.addSubscription(sub2);
    firstUser.manageSubscriptions();

    WebsiteMonitor monitor = new WebsiteMonitor(100, new ContentSizeStrategy());
    monitor.addUser(firstUser);
    monitor.scheduleChecks(2);

    monitor.setComparisonStrategy(new HtmlContentStrategy());
    monitor.scheduleChecks(2);

    monitor.setComparisonStrategy(new TextContentStrategy());
    monitor.scheduleChecks(2);

    IO.println("\n\n");
    firstUser.cancelSubscription("sub-1");
    firstUser.manageSubscriptions();

    monitor.checkForUpdates();
}