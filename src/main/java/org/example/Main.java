package org.example;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Bienvenu chez FoodFast !");
        DeliveryPlatform platform = new DeliveryPlatform();
        Restaurant restaurant = new Restaurant("FoodFast");

        ExecutorService executor = Executors.newFixedThreadPool(5);
        //executorService = gestionnaire de thread à la place de créer les threads manuellement

        for (int i = 0; i < 10; i++) {
            int orderNumber = i;

            executor.submit(() -> {
                Customer customer = new Customer("cust_" + orderNumber, "City");

                Dish dish = new Dish(
                        "Burger",
                        new BigDecimal("9.50"),
                        DishSize.SMALL
                );

                Map<Dish, Integer> dishes = new HashMap<>();
                dishes.put(dish, 1);

                Order order = new Order(dishes, customer, LocalDateTime.now());

                platform.placeOrder(order, restaurant);

                System.out.println(
                        Thread.currentThread().getName()
                                + " a traité la commande "
                                + order.getId()
                                + " -> " + order.getStatus()
                );
            });
        }

        executor.shutdown();
        executor.awaitTermination(10, TimeUnit.SECONDS);

        System.out.println("Toutes les commandes ont été traitées.");
    }
}