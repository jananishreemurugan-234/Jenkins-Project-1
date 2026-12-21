package com.devops.cart; 
import org.junit.jupiter.api.Test; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest; 
import org.springframework.test.web.servlet.MockMvc; 
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get; 
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*; 
@WebMvcTest(CartController.class) 
class CartControllerTest {    
    @Autowired    
    private MockMvc mockMvc;    
    @Test    
    void homeEndpointReturnsStatusUp() throws Exception {        
        mockMvc.perform(get("/"))               
        .andExpect(status().isOk())               
        .andExpect(jsonPath("$.status").value("UP"));    
    }    
    @Test    
    void itemsEndpointReturnsList() throws Exception {        
        mockMvc.perform(get("/api/items"))               
        .andExpect(status().isOk())               
        .andExpect(jsonPath("$[0]").value("Laptop"));    
    } 
}
