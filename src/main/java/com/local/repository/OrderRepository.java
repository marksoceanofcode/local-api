package com.local.repository;

import com.local.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository; //Enables use of @Repository

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    //Note: JpaRepository gives you findAll, findById, save, deleteById for free
}
