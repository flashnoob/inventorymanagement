package com.sachin.InventorySystem.model;


import jakarta.persistence.*;
import org.springframework.data.annotation.CreatedDate;

import java.time.Instant;

@Entity
public class Tenant extends BaseEntity {

  String name;
  String email;
  String Status;



}
