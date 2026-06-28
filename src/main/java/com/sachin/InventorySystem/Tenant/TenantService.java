package com.sachin.InventorySystem.Tenant;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

public interface TenantService {
    TenantResponse createTenant(CreateTenantRequest request);

    TenantResponse getTenant(Long id);

    Page<TenantResponse> getAllTenants(Pageable pageable);

    TenantResponse updateTenant(Long id, CreateTenantRequest request);

    void deleteTenant(Long id);
}

