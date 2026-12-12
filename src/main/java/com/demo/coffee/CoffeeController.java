
package com.demo.coffee;

import com.demo.coffee.entity.Coffee;
import com.demo.coffee.service.CoffeeService;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/coffee")
public class CoffeeController {

    private final ChatClient chatClient;
    private final CoffeeService coffeeService;

    // Constructor
    public CoffeeController(
            ChatClient.Builder builder,
            CoffeeService coffeeService) {

        this.chatClient = builder.build();
        this.coffeeService = coffeeService;
    }

    // GEMINI AI COFFEE RECOMMENDATION
    @GetMapping
    public String recommend(
            @RequestParam(defaultValue = "sleepy") String mood,
            @RequestParam(defaultValue = "any") String temperature) {

        return chatClient.prompt()
                .system("""
                        You are a friendly coffee barista.
                        Recommend a suitable coffee based on the user's mood
                        and preferred temperature.
                        """)
                .user("""
                        My mood is %s and my preferred temperature is %s.
                        Recommend a coffee.
                        """.formatted(mood, temperature))
                .call()
                .content();
    }

    // CREATE COFFEE
    @PostMapping("/api/coffees")
    public Coffee addCoffee(@RequestBody Coffee coffee) {
        return coffeeService.addCoffee(coffee);
    }

    // READ ALL COFFEES
    @GetMapping("/api/coffees")
    public List<Coffee> getAllCoffees() {
        return coffeeService.getAllCoffees();
    }

    // READ COFFEE BY ID
    @GetMapping("/api/coffees/{id}")
    public ResponseEntity<Coffee> getCoffeeById(
            @PathVariable Integer id) {

        return coffeeService.getCoffeeById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE COFFEE
    @PutMapping("/api/coffees/{id}")
    public ResponseEntity<Coffee> updateCoffee(
            @PathVariable Integer id,
            @RequestBody Coffee coffee) {

        try {
            Coffee updatedCoffee =
                    coffeeService.updateCoffee(id, coffee);

            return ResponseEntity.ok(updatedCoffee);

        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE COFFEE
    @DeleteMapping("/api/coffees/{id}")
    public ResponseEntity<Void> deleteCoffee(
            @PathVariable Integer id) {

        coffeeService.deleteCoffee(id);
        return ResponseEntity.noContent().build();
    }
}
