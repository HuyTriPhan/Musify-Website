package com.example.musify_web.controller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.musify_web.document.User;
import com.example.musify_web.dto.AuthRequest;
import com.example.musify_web.dto.AuthResponse;
import com.example.musify_web.dto.RegisterRequest;
import com.example.musify_web.dto.UserResponse;
import com.example.musify_web.service.AppUserDetailsService;
import com.example.musify_web.service.UserService;
import com.example.musify_web.util.JwtUtil;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final AuthenticationManager authenticationManager;
    private final AppUserDetailsService userDetailsService;
    private final JwtUtil jwtUtil;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest request) {
        try {
            User existingUser = userService.findByEmail(request.getEmail());
            if (request.getPortal().equalsIgnoreCase("admin") &&
                    existingUser.getRole().name().equalsIgnoreCase("USER")) {
                return ResponseEntity.badRequest().body("Email/Password is incorrect");
            }
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));

            UserDetails userDetails = userDetailsService.loadUserByUsername(request.getEmail());

            // ✅ Tạo token thật
            String token = jwtUtil.generateToken(userDetails, existingUser.getRole().name());

            // ✅ Trả về token thật thay vì hardcode
            return ResponseEntity.ok(new AuthResponse(token, request.getEmail(), existingUser.getRole().name()));

        } catch (BadCredentialsException e) {
            return ResponseEntity.badRequest().body("Email/Password is incorrect");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        try {
            UserResponse response = userService.registerUser(request);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

    @PostMapping("/promote-admin")
    public ResponseEntity<?> promoteToAdmin(@RequestBody Map<String, String> request) {
        try {
            String email = request.get("email");

            User user = userService.promoteToAdmin(email);

            return ResponseEntity.ok(
                    new AuthResponse(null, email, "ADMIN"));

        } catch (Exception e) {
            System.out.println(e.getMessage());
            return ResponseEntity.badRequest().body("Failed to promote user to admin");
        }
    }

}
