package com.fitnesstrackingapp.fitness_tracker.service;

import com.fitnesstrackingapp.fitness_tracker.dto.ProductRequest;
import com.fitnesstrackingapp.fitness_tracker.dto.ProductResponse;
import com.fitnesstrackingapp.fitness_tracker.dto.UserResponse;
import com.fitnesstrackingapp.fitness_tracker.entity.Product;
import com.fitnesstrackingapp.fitness_tracker.repository.PerformanceMetricsRepository;
import com.fitnesstrackingapp.fitness_tracker.repository.ProductRepository;
import com.fitnesstrackingapp.fitness_tracker.repository.UserRepository;
import com.fitnesstrackingapp.fitness_tracker.repository.WorkoutRepository;
import com.fitnesstrackingapp.fitness_tracker.util.Convertor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.NoSuchElementException;

@RequiredArgsConstructor
@Service
public class AdminService {

    private final Convertor convertor;
    private final UserRepository userRepository;
    private final WorkoutRepository workoutRepository;
    private final PerformanceMetricsRepository performanceMetricsRepository;
    private final ProductRepository productRepository;
    public List<UserResponse> getAllUserInfo() {

        var users = userRepository.findAll();

        return convertor.userMapper(users);
    }

    public List<ProductResponse> getAllProduct() {

        var products = productRepository.findAll();

        return convertor.productMapper(products);
    }



    public ResponseEntity<String> addImageOfProduct(MultipartFile image, Integer code) throws IOException {
        if (image.isEmpty()) {
            throw new IllegalArgumentException("Image is empty");
        }

        var product = productRepository.findByCode(code)
                .orElseThrow(() -> new NoSuchElementException("Product not found"));

        product.setImage(image.getBytes());
        productRepository.save(product);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Product image uploaded successfully");
    }

    public ResponseEntity<?> addProduct(ProductRequest request) {
        var product = productRepository.findByCode(request.code());
        if (product.isPresent()) {
            throw new IllegalStateException("Product already exists");
        }

        var newProduct = Product.builder()
                .description(request.description())
                .name(request.name())
                .calories(request.calories())
                .protein(request.protein())
                .carbs(request.carbs())
                .fat(request.fat())
                .code(request.code())
                .build();

        productRepository.save(newProduct);

        // Return response with a message
        return ResponseEntity.status(HttpStatus.CREATED).body("Product successfully created");
    }

    public ResponseEntity<?> deleteProduct(Integer code) {
        var product = productRepository.findByCode(code)
                .orElseThrow(() -> new NoSuchElementException("Product does not exist"));

        productRepository.delete(product);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}