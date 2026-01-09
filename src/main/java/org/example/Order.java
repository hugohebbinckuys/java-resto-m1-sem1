package org.example;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

public class Order {
    private String id;
    private OrderStatus status; // same
    private Map<Dish, Integer> dishes;
    private Customer customer;
    private LocalDateTime orderDate;

    public Order (Map<Dish, Integer> dishes, Customer customer, LocalDateTime orderDate){
        this.id = UUID.randomUUID().toString();
        this.status = OrderStatus.PENDING;
        this.dishes = dishes;
        this.customer = customer;
        this.orderDate = orderDate;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public Map<Dish, Integer> getDishes() {
        return dishes;
    }

    public void setDishes(Map<Dish, Integer> dishes) {
        this.dishes = dishes;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDateTime orderDate) {
        this.orderDate = orderDate;
    }

    public BigDecimal calculateTotalPrice() {
        BigDecimal total = BigDecimal.valueOf(0.0);
        for (Map.Entry<Dish, Integer> dish : dishes.entrySet()){
            total.add(dish.getKey().getPrice().multiply(BigDecimal.valueOf(dish.getValue())));
        }
        return total;
    }

}
