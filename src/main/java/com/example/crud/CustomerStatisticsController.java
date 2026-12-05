package com.example.crud;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Team collaboration endpoint, contributed via Pull Request by student 72348.
 * GET /api/customers/statistics returns the current number of customers.
 */
@RestController
public class CustomerStatisticsController {

    private static final String CONTRIBUTOR_STUDENT_ID = "72348";

    private final CustomerRepository repo;

    public CustomerStatisticsController(CustomerRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/api/customers/statistics")
    public CustomerStatistics statistics() {
        return new CustomerStatistics(repo.count(), CONTRIBUTOR_STUDENT_ID);
    }

    public record CustomerStatistics(long totalCustomers, String contributorStudentId) {
    }
}
