package org.example.task1;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamCollectorsExample {
    public static void main(String[] args) {
        List<Order> orders = List.of(
                new Order("Laptop", 1200.0),
                new Order("Smartphone", 800.0),
                new Order("Laptop", 1500.0),
                new Order("Tablet", 500.0),
                new Order("Smartphone", 900.0)
        );

        Map<String, Double> result = orders.stream()
                .map(Order::getProduct)
                .distinct()
                .collect(Collectors.toMap(
                        product-> product,
                        product-> orders.stream()
                                .filter(order -> order.getProduct().equals(product))
                                .mapToDouble(Order::getCost)
                                .sum()
                ));
        result.entrySet().stream()
                .sorted((e1, e2)->e2.getValue().compareTo(e1.getValue()))
                .limit(3)
                .forEach(e-> System.out.println(e.getKey()+": "+e.getValue()));
    }
}