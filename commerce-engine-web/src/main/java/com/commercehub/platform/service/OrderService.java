package com.commercehub.platform.service;

import com.commercehub.platform.entity.Order;

import java.util.List;

public interface OrderService {

    Order createOrder(Order order);

    Order getOrderById(Long orderId);

    List<Order> getAllOrders();

    Order cancelOrder(Long orderId);
}
