package com.example.demo.DTO;

import com.example.demo.Entity.User.UserRole;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDTO {
    private Long id;
    private String email;
    private String fullName;
    private String phoneNumber;
    private String address;
    private UserRole role;
    
    @Data
    public static class Register {
        @NotBlank
        @Email
        private String email;
        
        @NotBlank
        @Size(min = 6)
        private String password;
        
        @NotBlank
        private String fullName;
        
        private String phoneNumber;
    }
    
    @Data
    public static class Login {
        @NotBlank
        private String email;
        
        @NotBlank
        private String password;
    }
}