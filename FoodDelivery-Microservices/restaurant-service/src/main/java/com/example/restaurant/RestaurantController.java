package com.example.restaurant;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

@RestController
public class RestaurantController {

    private final RestaurantService restaurantService;

    // Inject RestaurantService
    public RestaurantController(RestaurantService restaurantService) {
        this.restaurantService = restaurantService;
    }

    @GetMapping("/menu/price")
    public ResponseEntity<Double> price(@RequestParam String item) {

        Double price = restaurantService.getPrice(item);

        if (price == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(price);
    }
}