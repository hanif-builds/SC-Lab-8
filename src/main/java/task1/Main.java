package task1;

import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Lab Task 1: Refactoring Legacy Code ===");
        List<String> data = List.of("Alice", "Bob", "Carol");

        System.out.println("\n--- BEFORE: legacy ReportManager ---");
        task1.legacy.ReportManager legacy = new task1.legacy.ReportManager();
        legacy.generate("PDF", data, true);
        try {
            legacy.generate(null, data, false);
        } catch (NullPointerException e) {
            System.out.println("Legacy code crashed on a null type: " + e.getClass().getSimpleName());
        }

        System.out.println("\n--- AFTER: refactored ReportManager ---");
        Map<String, ReportFormatter> formatters = Map.of(
                "PDF", new PdfFormatter(),
                "CSV", new CsvFormatter());
        ReportManager manager = new ReportManager(formatters, new EmailNotifier());

        manager.generate("PDF", data, true);
        manager.generate("CSV", data, false);
        manager.generate(null, data, false);   // no crash any more
        manager.generate("XML", data, false);  // unknown type is reported, not ignored silently

        System.out.println("\n--- AFTER: the same class with a fake Notifier injected ---");
        Notifier fakeNotifier = (recipient, message) ->
                System.out.println("[FakeNotifier] captured -> " + recipient + " | " + message);
        new ReportManager(formatters, fakeNotifier).generate("CSV", data, true);
    }
}
