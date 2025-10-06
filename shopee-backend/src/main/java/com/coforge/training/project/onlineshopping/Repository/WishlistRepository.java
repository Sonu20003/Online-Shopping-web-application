package com.coforge.training.project.onlineshopping.Repository;

import com.coforge.training.project.onlineshopping.model.Wishlist;
import com.coforge.training.project.onlineshopping.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface WishlistRepository extends JpaRepository<Wishlist, Long> {
    Optional<Wishlist> findByUser(User user);
}
