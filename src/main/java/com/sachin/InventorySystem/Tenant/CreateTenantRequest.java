package com.sachin.InventorySystem.Tenant;

import jakarta.validation.constraints.NotBlank;

public record CreateTenantRequest(

        @NotBlank
        String name,
        @NotBlank
        String email
) {
}