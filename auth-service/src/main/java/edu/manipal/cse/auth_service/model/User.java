package edu.manipal.cse.auth_service.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "USERS")
public class User {
    @Id
    private String userId;
    private String password;
    private String role;
    private String name;
}
