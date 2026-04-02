package com.local.model;

import jakarta.persistence.*; //jakarta fromally jpa, gives access to Annotations, EntityManager, Relationship Mappings & Query APIs
/*
Annotations: Used to define how Java classes relate to database tables (e.g., @Entity, @Table, @Id, and @Column).
EntityManager: The primary interface used to interact with the persistence context to create, read, update, and delete data.
Relationship Mappings: Annotations like @OneToMany and @ManyToOne that define how different database tables relate to each other.
Query APIs: Access to the Jakarta Persistence Query Language (JPQL)
*/

@Entity
@Table(name = "orders")
public class Order {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;
    private String product;
    private Integer quantity;
    private String status;

    //Getters
    public Long getId() { return id; }
    public String getCustomerName() { return customerName; }
    public String getProduct() { return product; }
    public Integer getQuantity() { return quantity; }
    public String getStatus() { return status; }

    //Setters
    public void setId(Long id) { this.id = id; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public void setProduct(String product) { this.product = product; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public void setStatus(String status) {this.status = status; }

}
