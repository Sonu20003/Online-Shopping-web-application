package com.coforge.training.project.onlineshopping.controller;

import com.coforge.training.project.onlineshopping.Service.CompareService;
import com.coforge.training.project.onlineshopping.model.CompareList;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/compare")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CompareController {

    private final CompareService compareService;

    @PostMapping("/add/{userId}/{productId}")
    public ResponseEntity<CompareList> addToCompare(@PathVariable Long userId, @PathVariable Long productId) {
        return ResponseEntity.ok(compareService.addProductToCompare(userId, productId));
    }

    @DeleteMapping("/remove/{userId}/{productId}")
    public ResponseEntity<CompareList> removeFromCompare(@PathVariable Long userId, @PathVariable Long productId) {
        return ResponseEntity.ok(compareService.removeProductFromCompare(userId, productId));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<CompareList> getCompareList(@PathVariable Long userId) {
        return ResponseEntity.ok(compareService.getUserCompareList(userId));
    }

    @DeleteMapping("/clear/{userId}")
    public ResponseEntity<String> clearCompareList(@PathVariable Long userId) {
        return ResponseEntity.ok(compareService.clearCompareList(userId));
    }
}
