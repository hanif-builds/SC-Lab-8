package task1;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Refactored ReportManager: all four smells from the lab are removed. */
public class ReportManager {

    private static final String ADMIN_EMAIL = "admin@company.com";

    private final Map<String, ReportFormatter> formatters;
    private final Notifier notifier;

    // Smell 4 fix: dependencies are injected through the constructor.
    public ReportManager(Map<String, ReportFormatter> formatters, Notifier notifier) {
        this.formatters = new HashMap<>(Objects.requireNonNull(formatters, "formatters must not be null"));
        this.notifier = Objects.requireNonNull(notifier, "notifier must not be null");
    }

    public void generate(String type, List<String> data, boolean sendEmail) {
        Objects.requireNonNull(data, "data must not be null");

        // Smell 1 fix: String.join instead of += inside a loop.
        String output = String.join(",", data);

        // Smell 2 fix: a null type no longer causes a NullPointerException (the lookup is null-safe).
        // Smell 3 fix: no if / else-if chain, the formatter is looked up by name.
        ReportFormatter formatter = formatters.get(type);
        if (formatter != null) {
            System.out.println(formatter.format(output));
        } else {
            System.out.println("Unsupported report type: " + type);
        }

        if (sendEmail) {
            notifier.send(ADMIN_EMAIL, output);
        }
    }
}
