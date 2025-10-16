package org.example.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class AuthenticationResponse {
    private String jwt;
    
    public AuthenticationResponse(String jwt) {
        this.jwt = jwt;
    }
}
