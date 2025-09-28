package STRUCTURAL_PATTERN.Adapter;

import java.util.List;

public class DatabaseDataGenerator {
    public List<DatabaseData> generateData() {
        // Simulate data generation
        return List.of(
            new DatabaseData(1, 100),
            new DatabaseData(2, 200),
            new DatabaseData(3, 300)
        );
    }
}
