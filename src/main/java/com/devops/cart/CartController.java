package com.devops.cart; 
import org.springframework.web.bind.annotation.GetMapping; 
import org.springframework.web.bind.annotation.RestController; 
import java.util.List; 
import java.util.Map; 
@RestController public class CartController {    
    @GetMapping("/")    
    public Map<String, Object> home() {        
        return Map.of(            
            "app", "Shopping Cart DevOps Demo",            
            "status", "UP",            
            "version", "1.0.0"       
         );    
        }    
        @GetMapping("/api/items")    
        public List<String> getItems() {        
            return List.of("Laptop", "Mechanical Keyboard", "USB-C Hub");    
        } 
    }