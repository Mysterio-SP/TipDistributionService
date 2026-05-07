import org.example.Delivery;
import org.example.DistributionResult;
import org.example.TipDistributionService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TipDistributionServiceTest {

    private final TipDistributionService service = new TipDistributionService();


    // нет сложной доставки, рест не участвует в программе
    @Test
    void testDistributionWithoutRestaurantAndWithoutHardDelivery() {

        Delivery delivery = new Delivery(1L, 100L, 200L, false, false);
        DistributionResult result = service.distribute(10000L, delivery);

        assertEquals(500L, result.getPlatformTipAmount());
        assertEquals(0L, result.getRestaurantTipAmount());
        assertEquals(9500L, result.getCourierTipAmount());
    }

    // нет сложной доставки, рест участвует в программе
    @Test
    void testDistributionWithRestaurantAndWithoutHardDelivery() {

        Delivery delivery = new Delivery(1L, 100L, 200L, false, true);
        DistributionResult result = service.distribute(10000L, delivery);

        assertEquals(500L, result.getPlatformTipAmount());
        assertEquals(1000L, result.getRestaurantTipAmount());
        assertEquals(8500L, result.getCourierTipAmount());
    }

    // есть сложная доставка, рест не участвует в программе
    @Test
    void testDistributionWithHardDelivery() {

        Delivery delivery = new Delivery(1L, 100L, 200L, true, false);
        DistributionResult result = service.distribute(10000L, delivery);

        assertEquals(0L, result.getPlatformTipAmount());
        assertEquals(0L, result.getRestaurantTipAmount());
        assertEquals(10000L, result.getCourierTipAmount());
    }

    // есть сложная доставка И рест участвует в программе
    @Test
    void testDistributionWithHardDeliveryAndRestaurant() {

        Delivery delivery = new Delivery(1L, 100L, 200L, true, true);
        DistributionResult result = service.distribute(10000L, delivery);

        assertEquals(0L, result.getPlatformTipAmount());
        assertEquals(1000L, result.getRestaurantTipAmount());
        assertEquals(9000L, result.getCourierTipAmount());
    }

    // проверяем, что округляется корректно
    @Test
    void testDistributionWithRounding() {
        Delivery delivery = new Delivery(1L, 100L, 200L, false, true);
        DistributionResult result = service.distribute(99L, delivery); // 0.99 руб

        assertEquals(4L, result.getPlatformTipAmount());
        assertEquals(9L, result.getRestaurantTipAmount());
        assertEquals(86L, result.getCourierTipAmount());

        assertEquals(99L, result.getPlatformTipAmount() +
                result.getRestaurantTipAmount() +
                result.getCourierTipAmount());
    }

    // Если чаевых 0
    @Test
    void testZeroTipAmount() {
        Delivery delivery = new Delivery(1L, 100L, 200L, false, true);
        DistributionResult result = service.distribute(0L, delivery);

        assertEquals(0L, result.getPlatformTipAmount());
        assertEquals(0L, result.getRestaurantTipAmount());
        assertEquals(0L, result.getCourierTipAmount());
    }

    // на всякий проверим, что будет если чаевые отрицательны
    @Test
    void testInvalidTipAmount() {
        Delivery delivery = new Delivery(1L, 100L, 200L, false, true);
        assertThrows(IllegalArgumentException.class, () -> {
            service.distribute(-100L, delivery);
        });
    }

    // если вдруг вместо delivery пришёл null
    @Test
    void testNullDelivery() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.distribute(1000L, null);
        });
    }

    // если чаевых очень мало, все они должны быть у курьера
    @Test
    void testDistributionWithVerySmallAmount() {

        Delivery delivery = new Delivery(1L, 100L, 200L, false, true);
        DistributionResult result = service.distribute(1L, delivery);

        assertEquals(0L, result.getPlatformTipAmount());
        assertEquals(0L, result.getRestaurantTipAmount());
        assertEquals(1L, result.getCourierTipAmount());
    }
}