package com.bookrepo.bookrepository.Controller;

import com.bookrepo.bookrepository.Entity.User;
import com.bookrepo.bookrepository.Service.UserService;
import com.bookrepo.bookrepository.Util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    // Register
    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody User user) {
        User savedUser = userService.registerUser(user);
        return ResponseEntity.ok(savedUser);
    }

    // Login
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody User user) {
        User validUser = userService.validateUser(user.getUsername(), user.getPassword());
        String token = jwtUtil.generateToken(validUser.getUsername());
        return ResponseEntity.ok(token);
    }
}
