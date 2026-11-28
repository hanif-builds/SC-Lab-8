package task1;

/** The real notifier. In a test you can pass a fake Notifier instead. */
public class EmailNotifier implements Notifier {

    @Override
    public void send(String recipient, String message) {
        System.out.println("[EmailNotifier] Sent to " + recipient + ": " + message);
    }
}
