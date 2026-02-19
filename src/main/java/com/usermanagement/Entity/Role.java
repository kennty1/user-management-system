package com.usermanagement.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "roles")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(unique = true, nullable = false)
    private RoleName name;

    private String description;

    public enum RoleName {
        ROLE_USER,
        ROLE_ADMIN,
        ROLE_MODERATOR;

        // This allows Spring/Jackson to convert "users" or "user" to ROLE_USER automatically
        public static RoleName fromString(String value) {
            if (value == null) return null;

            String normalized = value.toUpperCase();
            if (normalized.equals("USERS") || normalized.equals("USER")) {
                return ROLE_USER;
            }
            return RoleName.valueOf(normalized);
        }
    }
}

