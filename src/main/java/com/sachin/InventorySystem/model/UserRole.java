package com.sachin.InventorySystem.model;
import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(
        name = "user_roles",
        uniqueConstraints = {
                @UniqueConstraint(
                        columnNames = {"user_id", "role_id"}
                )
        }
)
public class UserRole extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "role_id", nullable = false)
    private Role role;
    Instant expires_at;
    Instant assigned_at;
//    @ManyToOne
//    private User assignedBy;
}
