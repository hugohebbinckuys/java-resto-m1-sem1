package org.example;

import java.util.UUID;

public class Customer {
    private String id;
    private String name;
    private String address;

    public Customer(String name, String address){
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.address = address;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }
}
