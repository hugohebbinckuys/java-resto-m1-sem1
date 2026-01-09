package org.example;

import java.math.BigDecimal;

public class Dish {
//    class org.example.Dish : String name, BigDecimal price, org.example.DishSize size
    private String name;
    private BigDecimal price;
    private DishSize size;

    public Dish (String name, BigDecimal price, DishSize size){
        this.name = name;
        this.price = price;
        this.size = size;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getPrice() {
        return price;
    }

}

