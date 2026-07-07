package com.sachin.InventorySystem.Tenant;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/tenants")
@RequiredArgsConstructor

public class TenantController {
    private final TenantService tenantService;

    
    
    TenantController(TenantService tenantService){
    	
    	this.tenantService=tenantService;
    }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TenantResponse createTenant(
            @Valid @RequestBody CreateTenantRequest request) {
        return tenantService.createTenant(request);
    }

    @GetMapping("/{id}")
    public TenantResponse getTenant(@PathVariable Long id) {
        return tenantService.getTenant(id);
    }

    @GetMapping
    public Page<TenantResponse> getAllTenants(Pageable pageable) {
        return tenantService.getAllTenants(pageable);
    }

    @PutMapping("/{id}")
    public TenantResponse updateTenant(
            @PathVariable Long id,
            @Valid @RequestBody CreateTenantRequest request) {
        return tenantService.updateTenant(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTenant(@PathVariable Long id) {
        tenantService.deleteTenant(id);
    }


}
