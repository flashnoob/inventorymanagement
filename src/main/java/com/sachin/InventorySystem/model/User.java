package com.sachin.InventorySystem.model;


import com.sachin.InventorySystem.Tenant.Tenant;
import jakarta.persistence.*;

@Entity
@Table(name = "users")

public class User extends BaseEntity {
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tenant_id")
    private Tenant tenant;
    private String name;
    private String email;
    private String password;
    private String Status;
}
