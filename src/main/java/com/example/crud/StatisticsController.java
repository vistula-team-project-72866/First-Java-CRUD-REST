package com.example.crud;

import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * GET /api/customers/statistics
 * Implemented by student 76034 (team collaboration Pull Request).
 *
 * The literal path "/api/customers/statistics" has priority over "/api/customers/{id}",
 * so it does not clash with CustomerRestController.getById().
 */
@RestController
public class StatisticsController {

    private static final String CONTRIBUTOR_STUDENT_ID = "76034";

    private final CustomerRepository repository;

    public StatisticsController(CustomerRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/api/customers/statistics")
    public Map<String, Object> statistics() {
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("totalCustomers", repository.count()); // calculated from the database, not hardcoded
        result.put("contributorStudentId", CONTRIBUTOR_STUDENT_ID);
        return result;
    }
}
