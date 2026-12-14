package com.example.orders;

import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;

@Service
public class OrdersService {

    private final RestaurantClient restaurantClient;
    private final OrderRepository orderRepository;

    public OrdersService(
            RestaurantClient restaurantClient,
            OrderRepository orderRepository) {
        this.restaurantClient = restaurantClient;
        this.orderRepository = orderRepository;
    }

    public String placeOrder(String customer, String item) {

        try {
            Double price = restaurantClient.getPrice(item);

            orderRepository.save(customer, item);

            return "Order for " + item + " costs " + price + " EGP";

        } catch (HttpClientErrorException.NotFound e) {
            return "Error: not on the menu";
        }
    }
}