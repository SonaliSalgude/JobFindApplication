package com.JobfindingPlatform.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Builder;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthResponseDTO {
    public String token;
    private String userEmail;
    public String message;
	
    public AuthResponseDTO(String token, String message) {
    	this.token=token;
    	this.message=message;
	}
    public String getToken() {
    	return token;
    }
    public void setToken(String token) {
    	this.token=token;
    }
    public String getMessage() {
    	return message;
    }
    public void setMessage(String message) {
    	this.message=message;
    }
	
}
