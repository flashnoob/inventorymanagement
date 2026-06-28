package com.sachin.InventorySystem.Tenant;

import java.time.Instant;

public record TenantResponse(
        Long id,
        String name,
        String email,
        Instant createdAt
) {
}