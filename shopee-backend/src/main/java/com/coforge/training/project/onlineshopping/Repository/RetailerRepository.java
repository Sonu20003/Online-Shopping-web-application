package com.coforge.training.project.onlineshopping.Repository;

import com.coforge.training.project.onlineshopping.model.Retailer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RetailerRepository extends JpaRepository<Retailer, Long> {
}