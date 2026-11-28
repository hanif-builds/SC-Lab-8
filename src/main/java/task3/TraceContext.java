package task3;

/**
 * A tiny imitation of SLF4J's MDC (Mapped Diagnostic Context).
 * The trace id is stored per thread. In a real server, threads are reused,
 * so an id that is not cleared would leak into the next request on that thread.
 */
public final class TraceContext {

    private static final ThreadLocal<String> TRACE_ID = new ThreadLocal<>();

    private TraceContext() {
    }

    public static void put(String traceId) {
        TRACE_ID.set(traceId);
    }

    public static String get() {
        return TRACE_ID.get();
    }

    public static void clear() {
        TRACE_ID.remove();
    }
}
