package com.coforge.training.project.onlineshopping.controller;

import com.coforge.training.project.onlineshopping.Repository.RetailerRepository;
import com.coforge.training.project.onlineshopping.model.Retailer;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AdminController {

    private final RetailerRepository retailerRepository;

    @GetMapping("/retailers")
    public ResponseEntity<List<Retailer>> getAllRetailers() {
        return ResponseEntity.ok(retailerRepository.findAll());
    }

    @DeleteMapping("/delete-retailer/{id}")
    public ResponseEntity<String> deleteRetailer(@PathVariable Long id) {
        retailerRepository.deleteById(id);
        return ResponseEntity.ok("Retailer deleted successfully");
    }

    @PostMapping("/approve-retailer/{id}")
    public ResponseEntity<String> approveRetailer(@PathVariable Long id) {
        // Simulate verification
        return ResponseEntity.ok("Retailer " + id + " verified successfully");
    }
}
