package com.test.customer.internal.entity;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "customers")
public class CustomerEntity {

    @Id
    private String id;

    private String name;
    private String email;

    protected CustomerEntity() {
        // JPA constructor
    }

    public CustomerEntity(String name, String email) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.email = email;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
}
