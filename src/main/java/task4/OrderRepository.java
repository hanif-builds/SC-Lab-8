package task4;

/** The "database". The real implementation would talk to a real database. */
public interface OrderRepository {
    void save(double total);
}
