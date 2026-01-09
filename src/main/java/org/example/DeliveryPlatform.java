package org.example;

import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.stream.Collectors;

public class DeliveryPlatform {
    private Map<String, Order> orders = new ConcurrentHashMap<>();

    public void insertOrderInDb (Order order){
        try(DatabaseConnection dbConn = new DatabaseConnection();
            PreparedStatement stmt = dbConn.getConnection().prepareStatement("INSERT INTO orders (id, customer_name, order_date) VALUES (?, ?, ?)")
        ){
            stmt.setString(1, order.getId());
            stmt.setString(2, order.getCustomer().getName());
            stmt.setString(3, order.getOrderDate().toString());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void placeOrder(Order order, Restaurant resto){
        order.setStatus(OrderStatus.IN_PREPARATION);
        this.orders.put(order.getId(), order);
        try{
            resto.prepare(order);
            order.setStatus(OrderStatus.COMPLETED);
            insertOrderInDb(order);
            System.out.println("Commande passée avec succès");
        }
        catch(OrderPreparationException e){
            System.out.println("La commande a échouée..." + e.getMessage());
        }
    }

    public Optional<Order> findOrderById (String orderId){
        Order order = this.orders.get(orderId);
        return Optional.ofNullable(order);
    }

    public List<Order> findOrderByCustomer (Customer customer){
        return this.orders.values().stream().filter(order ->order.getCustomer().equals(customer)).collect(Collectors.toList());
    }

    public List<Order> findOrderByStatus (OrderStatus status){
        return this.orders.values().stream().filter(order-> order.getStatus().equals(status)).collect(Collectors.toList());
    }

}
