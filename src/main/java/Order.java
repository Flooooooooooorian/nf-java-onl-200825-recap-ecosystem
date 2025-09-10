import java.time.Instant;
import java.util.List;

public record Order(
        String id,
        Instant createdAt,
        List<Product> products
) {
}
