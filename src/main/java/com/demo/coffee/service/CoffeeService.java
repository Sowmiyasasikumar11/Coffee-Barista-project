package com.demo.coffee.service;
import com.demo.coffee.entity.Coffee;
import com.demo.coffee.repository.CoffeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CoffeeService {

    private final CoffeeRepository coffeeRepository;

    public CoffeeService(CoffeeRepository coffeeRepository) {
        this.coffeeRepository = coffeeRepository;
    }

    public Coffee addCoffee(Coffee coffee) {
        return coffeeRepository.save(coffee);
    }

    public List<Coffee> getAllCoffees() {
        return coffeeRepository.findAll();
    }

    public Optional<Coffee> getCoffeeById(Integer id) {
        return coffeeRepository.findById(id);
    }

    public Coffee updateCoffee(Integer id, Coffee updatedCoffee) {

        Coffee existingCoffee = coffeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Coffee not found"));

        existingCoffee.setName(updatedCoffee.getName());
        existingCoffee.setDescription(updatedCoffee.getDescription());
        existingCoffee.setPrice(updatedCoffee.getPrice());
        existingCoffee.setCategory(updatedCoffee.getCategory());
        existingCoffee.setImageUrl(updatedCoffee.getImageUrl());
        existingCoffee.setAvailability(updatedCoffee.getAvailability());

        return coffeeRepository.save(existingCoffee);
    }

    public void deleteCoffee(Integer id) {
        coffeeRepository.deleteById(id);
    }
}
