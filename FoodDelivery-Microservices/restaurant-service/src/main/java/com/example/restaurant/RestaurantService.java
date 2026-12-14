package com.example.restaurant;

import org.springframework.stereotype.Service;

@Service
public class RestaurantService {

    private final MenuRepository menuRepository;

    public RestaurantService(MenuRepository menuRepository) {
        this.menuRepository = menuRepository;
    }

    public Double getPrice(String item) {
        return menuRepository.findPrice(item);
    }
}