package com.example.demo.payload;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class JwtResponse {
    private String token;
    private Long userId;
    private String username;
    private String email;
    
        public JwtResponse(String token, Long userId, String username, String email) {
            this.token = token;
            this.userId = userId;
            this.username = username;
            this.email = email;
        }
    
    // ...existing
    @Override
    public String toString() {
        return "JwtResponse{" +
                "token='" + token + '\'' +
                ", userId=" + userId +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
