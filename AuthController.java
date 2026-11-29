package controller;

import org.springframework.web.bind.annotation.*;

import security.JwtUtil;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password) {

        // Simple demo authentication
        if ("admin".equals(username) && "admin123".equals(password)) {

            return JwtUtil.generateToken(username);
        }

        return "Invalid username or password";
    }
}