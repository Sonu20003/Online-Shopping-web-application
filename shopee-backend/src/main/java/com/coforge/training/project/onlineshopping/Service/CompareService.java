package com.coforge.training.project.onlineshopping.Service;

import com.coforge.training.project.onlineshopping.Repository.CompareRepository;
import com.coforge.training.project.onlineshopping.Repository.ProductRepository;
import com.coforge.training.project.onlineshopping.Repository.UserRepository;
import com.coforge.training.project.onlineshopping.model.CompareList;
import com.coforge.training.project.onlineshopping.model.Product;
import com.coforge.training.project.onlineshopping.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CompareService {

    private final CompareRepository compareRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    public CompareList addProductToCompare(Long userId, Long productId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        CompareList compareList = compareRepository.findByUser(user)
                .orElseGet(() -> {
                    CompareList newList = new CompareList();
                    newList.setUser(user);
                    return newList;
                });

        // Enforce a max of 4 products
        if (compareList.getProducts().size() >= 4) {
            throw new RuntimeException("You can only compare up to 4 products");
        }

        compareList.getProducts().add(product);
        return compareRepository.save(compareList);
    }

    public CompareList removeProductFromCompare(Long userId, Long productId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        CompareList compareList = compareRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Compare list not found"));

        compareList.getProducts().removeIf(p -> p.getId().equals(productId));
        return compareRepository.save(compareList);
    }

    public CompareList getUserCompareList(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return compareRepository.findByUser(user)
                .orElseGet(() -> {
                    CompareList newList = new CompareList();
                    newList.setUser(user);
                    return compareRepository.save(newList);
                });
    }

    public String clearCompareList(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        CompareList compareList = compareRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Compare list not found"));

        compareList.getProducts().clear();
        compareRepository.save(compareList);
        return "Compare list cleared successfully";
    }
}
