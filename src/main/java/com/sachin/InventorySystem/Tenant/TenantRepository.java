package com.sachin.InventorySystem.Tenant;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

public interface TenantRepository extends JpaRepository<Tenant,Long> {
    boolean existsByNameAndEmail(String name, String email);

}
