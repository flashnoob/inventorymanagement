package com.sachin.InventorySystem.Tenant;
import static org.mockito.Mockito.when;

import com.sachin.InventorySystem.configuration.SecurityConfig;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;
import java.time.Instant;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TenantController.class)
//@AutoConfigureMockMvc(addFilters = false)
@Import(SecurityConfig.class)
class TenantControllerTest {
    @Autowired
    MockMvc mockMvc;
    @Autowired
    ObjectMapper objectMapper;

    @MockitoBean
    TenantService tenantService;
    @Test
    @WithMockUser
    void createTenantSuccessTest() throws Exception {
       var request= new CreateTenantRequest("sachin","sachin@Insuredmine.com");
        when(tenantService.createTenant(request))
                .thenReturn(new TenantResponse(1l,"sachin","sachin@Insuredmine.com", Instant.now()));

        mockMvc.perform(post("/api/v1/tenants")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request))
                )
                .andExpect(status().is2xxSuccessful());

//        verify(tenantService).getTenant(1L);


    }

//    @Test
//    void getTenant() {
//    }
//
//    @Test
//    void getAllTenants() {
//    }
//
//    @Test
//    void updateTenant() {
//    }
//
//    @Test
//    void deleteTenant() {
//    }
}