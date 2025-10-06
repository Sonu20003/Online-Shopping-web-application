package com.coforge.training.project.onlineshopping.model;

import lombok.Data;
import jakarta.persistence.*;

@Entity
@Table(name = "admins")
@PrimaryKeyJoinColumn(name = "user_id")
@Data
public class Admin extends User {
    public Admin() {
        this.setRole(Role.ADMIN);
    }
}