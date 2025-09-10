import lombok.Builder;
import lombok.With;

import java.time.Instant;
import java.util.List;

@Builder
@With
public record Order(
        String id,
        Instant createdAt,
        OrderStatus status,
        List<Product> products
) {

    public Order(String id, Instant createdAt, List<Product> products) {
        this(id, createdAt, OrderStatus.PROCESSING, products);
    }
}
