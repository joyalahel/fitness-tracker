package com.fitnesstrackingapp.fitness_tracker.repository;

import com.fitnesstrackingapp.fitness_tracker.entity.Product;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface ProductRepository extends MongoRepository<Product, String> {
    Optional<Product> findByCode(Integer code);
}