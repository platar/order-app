package com.example.orderapp.service;

import com.example.orderapp.dto.OrderRequest;
import com.example.orderapp.dto.OrderResponse;
import com.example.orderapp.exception.OrderNotFoundException;
import com.example.orderapp.model.Order;
import com.example.orderapp.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class OrderService {
    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public List<OrderResponse> findAll() {
        return orderRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public OrderResponse findById(Long id) {
        return toResponse(findOrder(id));
    }

    @Transactional
    public OrderResponse create(OrderRequest request) {
        Order order = new Order(
                request.orderNumber(),
                request.customerName(),
                request.totalAmount(),
                request.status()
        );
        return toResponse(orderRepository.save(order));
    }

    @Transactional
    public OrderResponse update(Long id, OrderRequest request) {
        Order order = findOrder(id);
        order.setOrderNumber(request.orderNumber());
        order.setCustomerName(request.customerName());
        order.setTotalAmount(request.totalAmount());
        order.setStatus(request.status());
        return toResponse(orderRepository.save(order));
    }

    @Transactional
    public void delete(Long id) {
        if (!orderRepository.existsById(id)) {
            throw new OrderNotFoundException(id);
        }
        orderRepository.deleteById(id);
    }

    private Order findOrder(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException(id));
    }

    private OrderResponse toResponse(Order order) {
        return new OrderResponse(
                order.getId(),
                order.getOrderNumber(),
                order.getCustomerName(),
                order.getTotalAmount(),
                order.getStatus(),
                order.getCreatedAt()
        );
    }
}
