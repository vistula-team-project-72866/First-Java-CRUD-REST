package com.example.crud;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customers")
public class CustomerRestController {

    private final CustomerRepository repository;

    public CustomerRestController(CustomerRepository repository) {
        this.repository = repository;
    }

    // GET /api/customers  and  GET /api/customers?name=John
    @GetMapping
    public List<Customer> getAll(@RequestParam(required = false) String name) {
        if (StringUtils.hasText(name)) {
            return repository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(name, name);
        }
        return repository.findAll();
    }

    // GET /api/customers/{id}  -> 200 or 404
    @GetMapping("/{id}")
    public ResponseEntity<Customer> getById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/customers  -> 201 or 400
    @PostMapping
    public ResponseEntity<Customer> create(@RequestBody Customer customer) {
        if (!isValid(customer)) {
            return ResponseEntity.badRequest().build();
        }
        Customer created = new Customer(customer.getFirstName(), customer.getLastName(), customer.getEmail());
        Customer saved = repository.save(created);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // PUT /api/customers/{id}  -> 200, 400 or 404
    @PutMapping("/{id}")
    public ResponseEntity<Customer> update(@PathVariable Long id, @RequestBody Customer customer) {
        if (!isValid(customer)) {
            return ResponseEntity.badRequest().build();
        }
        return repository.findById(id)
                .map(existing -> {
                    existing.setFirstName(customer.getFirstName());
                    existing.setLastName(customer.getLastName());
                    existing.setEmail(customer.getEmail());
                    return ResponseEntity.ok(repository.save(existing));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE /api/customers/{id}  -> 204 or 404
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private boolean isValid(Customer c) {
        return c != null && StringUtils.hasText(c.getFirstName()) && StringUtils.hasText(c.getLastName());
    }
}
