package com.pakin.coffeemenu.service;

import com.pakin.coffeemenu.model.Coffee;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class CoffeeService {

    private final List<Coffee> coffees = new ArrayList<>();
    private final AtomicLong nextId = new AtomicLong(3);

    public CoffeeService() {
        coffees.add(new Coffee(1L, "Espresso", 45.0));
        coffees.add(new Coffee(2L, "Latte", 55.0));
    }

    public synchronized List<Coffee> findAll() {
        return new ArrayList<>(coffees);
    }

    public synchronized Optional<Coffee> findById(Long id) {
        return coffees.stream()
                .filter(coffee -> coffee.getId().equals(id))
                .findFirst();
    }

    public synchronized Coffee create(Coffee request) {
        Coffee coffee = new Coffee(nextId.getAndIncrement(), request.getName(), request.getPrice());
        coffees.add(coffee);
        return coffee;
    }

    public synchronized Optional<Coffee> update(Long id, Coffee request) {
        return findById(id).map(coffee -> {
            coffee.setName(request.getName());
            coffee.setPrice(request.getPrice());
            return coffee;
        });
    }

    public synchronized boolean delete(Long id) {
        return coffees.removeIf(coffee -> coffee.getId().equals(id));
    }

    public synchronized List<Coffee> searchByName(String name) {
        String keyword = name == null ? "" : name.toLowerCase();
        return coffees.stream()
                .filter(coffee -> coffee.getName().toLowerCase().contains(keyword))
                .toList();
    }
}
