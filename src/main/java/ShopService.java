import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class ShopService {
    private ProductRepo productRepo = new ProductRepo();
    private OrderRepo orderRepo = new OrderMapRepo();

    public Order addOrder(List<String> productIds) {
        List<Product> products = new ArrayList<>();
        for (String productId : productIds) {
            Optional<Product> productToOrder = productRepo.getProductById(productId);
            if (productToOrder.isEmpty()) {
                System.out.println("Product mit der Id: " + productId + " konnte nicht bestellt werden!");
                return null;
            }
            products.add(productToOrder.get());
        }

//        Order newOrder = new Order(UUID.randomUUID().toString(), Instant.now().truncatedTo(ChronoUnit.SECONDS), products);
        Order newOrder = Order.builder()
                .id(UUID.randomUUID().toString())
                .createdAt(Instant.now())
                .products(products)
                .status(OrderStatus.PROCESSING)
                .build();

        return orderRepo.addOrder(newOrder);
    }

    public List<Order> getOrderByStatus(OrderStatus status) {
        return orderRepo.getOrders().stream()
                .filter(order -> order.status().equals(status))
                .toList();
    }

    public Optional<Order> getOldestOrderPerStatus(OrderStatus status) {
        return getOrderByStatus(status).stream()
                .sorted((o1, o2) -> o1.createdAt().compareTo(o2.createdAt()))
                .findFirst();
    }
}
