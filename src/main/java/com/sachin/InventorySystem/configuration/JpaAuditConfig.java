package com.sachin.InventorySystem.configuration;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@Configuration
//auditorAwareRef = "auditorAwareImpl"/
@EnableJpaAuditing()
public class JpaAuditConfig {
}