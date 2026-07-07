package com.sachin.InventorySystem.Tenant;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TenantRepository extends JpaRepository<Tenant,Long> {
    boolean existsByNameAndEmail(String name, String email);

}
