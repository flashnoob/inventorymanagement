package com.sachin.InventorySystem.Tenant;


import com.sachin.InventorySystem.model.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Tenant extends BaseEntity {
  @Column(nullable = false, unique = true)
  private String name;
  @Column(nullable = false, unique = true)
  private String email;
  @Column(nullable = false )
  private String status="active";
}
