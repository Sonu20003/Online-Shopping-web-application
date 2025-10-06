package com.coforge.training.project.onlineshopping.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.HashSet;
import java.util.Set;

@Entity
@Data
@Table(name = "compare_lists")
public class CompareList {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // One compare list per user
    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    // Many products can be added for comparison
    @ManyToMany
    @JoinTable(
            name = "compare_products",
            joinColumns = @JoinColumn(name = "compare_list_id"),
            inverseJoinColumns = @JoinColumn(name = "product_id")
    )
    private Set<Product> products = new HashSet<>();

    public CompareList() {}
}
