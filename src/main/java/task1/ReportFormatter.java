package task1;

/** Smell 3 fix: each report format is its own class behind this interface. */
public interface ReportFormatter {
    String format(String data);
}
