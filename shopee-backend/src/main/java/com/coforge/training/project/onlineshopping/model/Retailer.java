package com.coforge.training.project.onlineshopping.model;

import lombok.Data;
import jakarta.persistence.*;

@Entity
@Data
@Table(name = "retailers")
@PrimaryKeyJoinColumn(name = "user_id")
public class Retailer extends User {

    private String businessName;
    private double totalRevenue;

    public Retailer() {
        this.setRole(Role.RETAILER);
    }
}
