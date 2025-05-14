package edu.manipal.cse.auth_service.controller;

import edu.manipal.cse.auth_service.model.User;
import edu.manipal.cse.auth_service.repository.UserRepository;
import edu.manipal.cse.auth_service.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import edu.manipal.cse.auth_service.model.ErrorResponseDto;

import java.util.HashMap;
import java.util.Map;

import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;


@RestController
@RequestMapping("/auth")
@Tag(name = "Authentication", description = "Endpoints for user authentication")
public class AuthController {
    @Autowired
    private UserRepository userRepo;
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private PasswordEncoder encoder;

    @Operation(
        summary = "User login",
        description = "Authenticate user and return JWT token",
        requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Login credentials",
            required = true,
            content = @Content(
                schema = @Schema(
                    example = "{\"username\": \"admin\", \"password\": \"yourpassword\"}"
                )
            )
        ),
        responses = {
            @ApiResponse(responseCode = "200", description = "Login successful, returns JWT token"),
            @ApiResponse(responseCode = "401", description = "Invalid credentials", content = @Content(schema = @Schema(implementation = edu.manipal.cse.auth_service.model.ErrorResponseDto.class)))
        }
    )
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> login) {
        String username = login.get("username");
        String password = login.get("password");
        User user = userRepo.findByUserId(username)
                .orElse(null);
        if (user == null || !encoder.matches(password, user.getPassword())) {
            ErrorResponseDto error = new ErrorResponseDto(401, "Invalid credentials", "Invalid credentials");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(error);
        }
        String token = jwtUtil.generateToken(user);
        Map<String, Object> resp = new HashMap<>();
        resp.put("success", true);
        resp.put("status", 200);
        resp.put("message", "Login successful");
        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        data.put("role", user.getRole());
        data.put("userId", user.getUserId());
        data.put("name", user.getName());
        resp.put("data", data);
        resp.put("error", null);
        resp.put("timestamp", java.time.Instant.now().toString());
        return ResponseEntity.ok(resp);
    }
    @Operation(
            summary = "Register a new user",
            description = "Create a new user account",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "User registration details",
                    required = true,
                    content = @Content(
                            schema = @Schema(
                                    example = "{\"userId\": \"admin\", \"password\": \"yourpassword\", \"role\": \"USER\", \"name\": \"Admin\"}"
                            )
                    )
            ),
            responses = {
                    @ApiResponse(responseCode = "200", description = "Registration successful"),
                    @ApiResponse(responseCode = "400", description = "User already exists or invalid input", content = @Content(schema = @Schema(implementation = edu.manipal.cse.auth_service.model.ErrorResponseDto.class)))
            }
    )
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String, String> register) {
        String userId = register.get("userId");
        String password = register.get("password");
        String role = register.getOrDefault("role", "USER");
        String name = register.getOrDefault("name", "");

        if (userRepo.findByUserId(userId).isPresent()) {
            ErrorResponseDto error =
                    new ErrorResponseDto(400, "User already exists", "User already exists");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }

        User user = new User();
        user.setUserId(userId);
        user.setPassword(encoder.encode(password));
        user.setRole(role);
        user.setName(name);
        userRepo.save(user);

        Map<String, Object> resp = new HashMap<>();
        resp.put("success", true);
        resp.put("status", 200);
        resp.put("message", "Registration successful");
        resp.put("data", null);
        resp.put("error", null);
        resp.put("timestamp", java.time.Instant.now().toString());
        return ResponseEntity.ok(resp);
    }
}
