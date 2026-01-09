import org.example.*;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class TestOrderPreparation {

    @Test
    void placeOrder_shouldSetStatusCompletedOrCancelled_andNotCrash() {
        DeliveryPlatform platform = new DeliveryPlatform();
        Restaurant restaurant = new Restaurant("TestRestaurant");

        Customer customer = new Customer("cust1", "Lille");
        Dish dish = new Dish("Burger", new BigDecimal("8.50"), DishSize.SMALL);

        Map<Dish, Integer> dishes = new HashMap<>();
        dishes.put(dish, 1);

        Order order = new Order(dishes, customer, LocalDateTime.now());

        // verifier que ça ne lève PAS d’exception
        assertDoesNotThrow(() -> platform.placeOrder(order, restaurant));

        // La commande doit être présente dans la plateforme
        Optional<Order> storedOrder = platform.findOrderById(order.getId());
        assertTrue(storedOrder.isPresent());

        // Le statut doit être soit COMPLETED soit CANCELLED
        OrderStatus status = storedOrder.get().getStatus();
        assertTrue(
                status == OrderStatus.COMPLETED || status == OrderStatus.CANCELLED,
                "Le statut doit être COMPLETED ou CANCELLED"
        );
    }
}
