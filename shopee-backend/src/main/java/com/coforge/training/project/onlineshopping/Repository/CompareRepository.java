package com.coforge.training.project.onlineshopping.Repository;

import com.coforge.training.project.onlineshopping.model.CompareList;
import com.coforge.training.project.onlineshopping.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CompareRepository extends JpaRepository<CompareList, Long> {
    Optional<CompareList> findByUser(User user);
}
