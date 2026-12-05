package com.example.crud;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customers")
public class CustomerRestController {

    private final CustomerRepository repo;

    public CustomerRestController(CustomerRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Customer> getAll(@RequestParam(required = false) String name) {
        if (name == null || name.isBlank()) {
            return repo.findAll();
        }
        return repo.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(name, name);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Customer> getById(@PathVariable Long id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Customer> create(@RequestBody Customer customer) {
        if (isInvalid(customer)) {
            return ResponseEntity.badRequest().build();
        }
        Customer saved = repo.save(new Customer(customer.getFirstName(), customer.getLastName()));
        return ResponseEntity.created(URI.create("/api/customers/" + saved.getId())).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Customer> update(@PathVariable Long id, @RequestBody Customer customer) {
        if (isInvalid(customer)) {
            return ResponseEntity.badRequest().build();
        }
        return repo.findById(id).map(existing -> {
            existing.setFirstName(customer.getFirstName());
            existing.setLastName(customer.getLastName());
            return ResponseEntity.ok(repo.save(existing));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private boolean isInvalid(Customer c) {
        return c == null
                || c.getFirstName() == null || c.getFirstName().isBlank()
                || c.getLastName() == null || c.getLastName().isBlank();
    }
}