import org.example.*;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class TestOrders {

    @Test
    void findOrderById(){
        DeliveryPlatform instance = new DeliveryPlatform();

        Optional<Order> order = instance.findOrderById("ayo");
        assertTrue(order.isEmpty());
    }

    @Test
    void findOrderByCustomer() {
        LocalDateTime actual_date = LocalDateTime.now();

        DeliveryPlatform instance = new DeliveryPlatform();
        Customer cust = new Customer("cust_1", "Faches");
        Customer cust_2 = new Customer("cust_2", "Lille");
        DishSize small_size = DishSize.SMALL;
        BigDecimal burger_price = new BigDecimal("9.50");
        Dish burger = new Dish("burger", burger_price, small_size) ;
        Dish pizza = new Dish("pizza", burger_price, small_size) ;

        Map<Dish, Integer> dishes = new HashMap<>();
        dishes.put(burger, 1);

        Order cust1_first = new Order(dishes, cust, actual_date);
        Order cust1_second = new Order(dishes, cust_2, actual_date);
        Order cust2_first = new Order(dishes, cust, actual_date);

        Restaurant resto = new Restaurant("AlloResto");

        DeliveryPlatform deliveryPlat = new DeliveryPlatform();
        deliveryPlat.placeOrder(cust1_first, resto);
        deliveryPlat.placeOrder(cust2_first, resto);
        deliveryPlat.placeOrder(cust1_second, resto);


        Integer nb_orders_cust1 = deliveryPlat.findOrderByCustomer(cust).size();
        Integer nb_orders_cust2 = deliveryPlat.findOrderByCustomer(cust_2).size();

        assertEquals(2, nb_orders_cust1);
        assertEquals(1, nb_orders_cust2);
    }

    @Test
    void findOrderByStatus() {
        LocalDateTime actual_date = LocalDateTime.now();

        DeliveryPlatform instance = new DeliveryPlatform();
        Customer cust = new Customer("cust_1", "Faches");
        Customer cust_2 = new Customer("cust_2", "Lille");
        DishSize small_size = DishSize.SMALL;
        BigDecimal burger_price = new BigDecimal("9.50");
        Dish burger = new Dish("burger", burger_price, small_size) ;
        Dish pizza = new Dish("pizza", burger_price, small_size) ;

        Map<Dish, Integer> dishes = new HashMap<>();
        dishes.put(burger, 1);

        Order cust1_first = new Order(dishes, cust, actual_date);
        Order cust1_second = new Order(dishes, cust_2, actual_date);
        Order cust2_first = new Order(dishes, cust, actual_date);

        Restaurant resto = new Restaurant("AlloResto");

        DeliveryPlatform deliveryPlat = new DeliveryPlatform();
        deliveryPlat.placeOrder(cust1_first, resto);
        deliveryPlat.placeOrder(cust2_first, resto);
        deliveryPlat.placeOrder(cust1_second, resto);

        // changement de status
        OrderStatus in_progress = OrderStatus.IN_PREPARATION;
        cust1_first.setStatus(in_progress);
        Integer orders_in_progress = deliveryPlat.findOrderByStatus(in_progress).size();

        assertEquals(1, orders_in_progress);
    }


}
