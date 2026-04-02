package com.local.service;

import com.local.model.Order;
import com.local.repository.OrderRepository;
import org.springframework.stereotype.Service; //Enables use of @Service

import java.util.List;
import java.util.Optional;

@Service
public class OrderService {
    
    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository){ //Injects OrderRepository into the service. No need to use: new ..., Spring handles that
        this.orderRepository = orderRepository;
    }

    public List<Order> getAllOrders(){
        return orderRepository.findAll(); //Replace with this findAll(Pageable pageable) for pagination
    }

    public Optional<Order> getOrderById(Long id){
        return orderRepository.findById(id);
    }

    public Order createOrder(Order order){
        return orderRepository.save(order);
    }

    public Order updateOrder(Long id, Order updatedOrder){
        return orderRepository.findById(id).map(order -> {
            order.setCustomerName(updatedOrder.getCustomerName());
            order.setProduct(updatedOrder.getProduct());
            order.setQuantity(updatedOrder.getQuantity());
            order.setStatus(updatedOrder.getStatus());
            return orderRepository.save(order);
        }).orElseThrow(() -> new RuntimeException("Order not found: " + id));
    }

    public void deleteOrder(Long id){
        orderRepository.deleteById(id);
    }
}
