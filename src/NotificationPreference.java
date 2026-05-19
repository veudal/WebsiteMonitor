import java.util.List;

public class NotificationPreference {

    private static final List<String> validFrequencies = List.of("INSTANT", "DAILY", "WEEKLY");
    private static final List<String> validChannels = List.of("EMAIL", "SMS");

    private String frequency;
    private String channel;

    public NotificationPreference(String frequency, String channel) {
        this.frequency = frequency;
        this.channel = channel;
    }


    public boolean validate() {
        boolean valid = validFrequencies.contains(frequency) && validChannels.contains(channel);
        if (!valid) {
            System.out.println("Invalid preference — frequency: " + frequency + ", channel: " + channel);
        }
        return valid;
    }

    public List<String> getPreferences() {
        return List.of(frequency, channel);
    }
}