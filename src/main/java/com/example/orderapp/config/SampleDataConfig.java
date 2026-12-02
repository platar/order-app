package com.example.orderapp.config;

import com.example.orderapp.model.Order;
import com.example.orderapp.repository.OrderRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration
public class SampleDataConfig {
    @Bean
    public CommandLineRunner loadSampleData(OrderRepository orderRepository) {
        return args -> {
            if (orderRepository.count() == 0) {
                orderRepository.save(new Order("ORD-1001", "Anna Kowalska", new BigDecimal("249.99"), "NEW"));
                orderRepository.save(new Order("ORD-1002", "Jan Nowak", new BigDecimal("89.50"), "PAID"));
            }
        };
    }
}
