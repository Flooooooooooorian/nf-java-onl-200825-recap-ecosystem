import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class ShopServiceTest {

    @Test
    void addOrderTest() {
        //GIVEN
        ShopService shopService = new ShopService();
        List<String> productsIds = List.of("1");

        //WHEN
        Order actual = shopService.addOrder(productsIds);

        //THEN
        Order expected = new Order("-1", Instant.now(), List.of(new Product("1", "Apfel")));
//        assertEquals(actual.id(), expected.id());
        assertEquals(actual.products(), expected.products());
        assertEquals(actual.status(), expected.status());
    }

    @Test
    void addOrderTest_whenInvalidProductId_expectNull() {
        //GIVEN
        ShopService shopService = new ShopService();
        List<String> productsIds = List.of("1", "2");

        //WHEN
        Order actual = shopService.addOrder(productsIds);

        //THEN
        assertNull(actual);
    }

    @Test
    void getOrderByStatus_emptyList() {
        //GIVEN
        ShopService shopService = new ShopService();
        OrderStatus status = OrderStatus.PROCESSING;

        //WHEN
        List<Order> actual = shopService.getOrderByStatus(status);

        //THEN
        List<Order> expected = Collections.emptyList();
        assertEquals(actual, expected);
    }

    @Test
    void getOrderByStatus_returnOrder() {
        //GIVEN
        ShopService shopService = new ShopService();
        List<String> productsIds = List.of("1");
        Order expectedOrder = shopService.addOrder(productsIds);

        OrderStatus status = OrderStatus.PROCESSING;

        //WHEN
        List<Order> actual = shopService.getOrderByStatus(status);

        //THEN
        List<Order> expected = List.of(expectedOrder);
        assertEquals(actual, expected);
    }

    @Test
    void getOrderByStatus() {
        //GIVEN
        ShopService shopService = new ShopService();
        List<String> productsIds = List.of("1");
        Order expectedOrder = shopService.addOrder(productsIds);

        OrderStatus status = OrderStatus.COMPLETED;

        //WHEN
        List<Order> actual = shopService.getOrderByStatus(status);

        //THEN
        List<Order> expected = Collections.emptyList();
        assertEquals(actual, expected);
    }

    @Test
    void getOldestOrderPerStatus() {
        ShopService shopService = new ShopService();
        List<String> productsIds = List.of("1");
        Order expectedOrder1 = shopService.addOrder(productsIds);
        Order expectedOrder2 = shopService.addOrder(productsIds);
        Order expectedOrder3 = shopService.addOrder(productsIds);
        Order expectedOrder4 = shopService.addOrder(productsIds);

        Optional<Order> actual = shopService.getOldestOrderPerStatus(OrderStatus.PROCESSING);

        assertTrue(actual.isPresent());
        assertEquals(actual.get(), expectedOrder1);
    }
}
