package com.coforge.training.project.onlineshopping.Repository;

import com.coforge.training.project.onlineshopping.model.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdminRepository extends JpaRepository<Admin, Long> {
}
