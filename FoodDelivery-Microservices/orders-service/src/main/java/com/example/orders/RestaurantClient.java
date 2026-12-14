package com.example.orders;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class RestaurantClient {

    private final RestTemplate restTemplate;

    public RestaurantClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public Double getPrice(String item) {
        return restTemplate.getForObject(
                "http://localhost:8081/menu/price?item={item}",
                Double.class,
                item
        );
    }
}