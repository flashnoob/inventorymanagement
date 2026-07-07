package com.sachin.InventorySystem.Tenant;

import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface TenantMapper {
    Tenant toEntity(CreateTenantRequest request);
    TenantResponse toResponse(Tenant tenant);
}