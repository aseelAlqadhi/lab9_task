package com.example.orders;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@RestController
public class OrdersController {

    private final RestTemplate restTemplate;

    // Orders Service owns its order data.
    private final List<String> orders = new ArrayList<>();

    public OrdersController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @PostMapping("/orders")
    public String order(@RequestParam String customer,
                        @RequestParam String item) {
        try {
            // Ask Restaurant Service for the current menu price.
            Double price = restTemplate.getForObject(
                    "http://localhost:8081/menu/price?item={item}",
                    Double.class,
                    item
            );

            orders.add(customer + ":" + item);
            return "Order for " + item + " costs " + price + " EGP";

        } catch (HttpClientErrorException.NotFound e) {
            return "Error: not on the menu";
        }
    }
}
