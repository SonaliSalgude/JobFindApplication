package com.JobfindingPlatform.Security;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Date;

import org.springframework.stereotype.Component;

import com.JobfindingPlatform.Enum.Role;

@Component
public class JWTUtil {

    private final String secret = "jobfindingKey";  // simple secret key
    private final long expirationTime = 86400000;   // 24 hours in milliseconds

    // ✅ Generate a simple encoded token (not a real JWT)
    public String generateToken(String userEmail, Role role) {
        long currentTime = System.currentTimeMillis();
        long expiryTime = currentTime + expirationTime;

        // Create a simple token string: email|role|expiry|secret
        String tokenData = userEmail + "|" + role.name() + "|" + expiryTime + "|" + secret;

        // Encode token using Base64
        return Base64.getEncoder().encodeToString(tokenData.getBytes(StandardCharsets.UTF_8));
    }

    // ✅ Extract user email from token
    public String extractUserName(String token) {
        try {
            String decoded = new String(Base64.getDecoder().decode(token), StandardCharsets.UTF_8);
            String[] parts = decoded.split("\\|");
            return parts[0]; // userEmail
        } catch (Exception e) {
            return null;
        }
    }

    // ✅ Validate token (check expiry and secret)
    public boolean validateToken(String token) {
        try {
            String decoded = new String(Base64.getDecoder().decode(token), StandardCharsets.UTF_8);
            String[] parts = decoded.split("\\|");
            if (parts.length != 4) return false;

            long expiryTime = Long.parseLong(parts[2]);
            String tokenSecret = parts[3];

            // Check if token has expired or secret doesn't match
            return (expiryTime > System.currentTimeMillis()) && secret.equals(tokenSecret);
        } catch (Exception e) {
            return false;
        }
    }
}
