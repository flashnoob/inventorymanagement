package com.sachin.InventorySystem.Tenant;

import com.sachin.InventorySystem.exception.DuplicateResourceException;
import com.sachin.InventorySystem.exception.ResourceNotFoundException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class TenantServiceImpl implements TenantService {
    TenantRepository tenantRepository;
    TenantMapper tenantMapper;
    TenantServiceImpl(TenantRepository tenantRepository,TenantMapper tenantMapper) {
    this.tenantRepository=tenantRepository;
    this.tenantMapper=tenantMapper;
    }

    @Override
    public TenantResponse createTenant(CreateTenantRequest request) {
        if (tenantRepository.existsByNameAndEmail(
                request.name(),
                request.email())) {

            throw new DuplicateResourceException(
                    "Tenant with given name and email already exists");
        }
var tenantData=tenantMapper.toEntity(request);
        return tenantMapper.toResponse(tenantRepository.save(tenantData)) ;
    }

    @Override
    public TenantResponse getTenant(Long id) {
        Tenant tenant = tenantRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Tenant not found: " + id));

        return tenantMapper.toResponse(tenant);
    }

    @Override
    public Page<TenantResponse> getAllTenants(Pageable pageable) {
        return null;
    }

    @Override
    public TenantResponse updateTenant(Long id, CreateTenantRequest request) {
        return null;
    }

    @Override
    public void deleteTenant(Long id) {

    }
}

