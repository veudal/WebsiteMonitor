public interface CommunicationChannel {
    void send(Notification notification);
    String getChannelType();
    boolean isAvailable();
}