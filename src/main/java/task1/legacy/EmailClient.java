package task1.legacy;

/** Stand-in for the static EmailClient used by the legacy code (the lab only shows the call). */
public class EmailClient {

    public static void sendStatic(String to, String body) {
        System.out.println("[EmailClient] Sent to " + to + ": " + body);
    }
}
