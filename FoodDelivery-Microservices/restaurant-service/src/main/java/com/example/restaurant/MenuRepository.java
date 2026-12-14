package com.example.restaurant;

import org.springframework.stereotype.Repository;
import java.util.HashMap;
import java.util.Map;

@Repository
public class MenuRepository {

    private final Map<String, Double> menuPrices =
            new HashMap<>(Map.of(
                    "pizza", 120.0,
                    "burger", 90.0
            ));

    public Double findPrice(String item) {
        return menuPrices.get(item);
    }
}