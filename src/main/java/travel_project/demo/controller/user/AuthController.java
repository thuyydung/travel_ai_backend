package travel_project.demo.controller.user;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import travel_project.demo.dto.request.LoginRequest;
import travel_project.demo.dto.request.RegisterRequest;
import travel_project.demo.dto.request.UpdateProfileRequest;
import travel_project.demo.entity.User;
import travel_project.demo.service.AuthService;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/auth")
@CrossOrigin(originPatterns = "http://localhost:*", allowCredentials = "true")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        try {
            User user = authService.register(request);
            return ResponseEntity.ok(Map.of("message", "Đăng ký thành công!", "user", user));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            Map<String, Object> res = authService.login(request);
            return ResponseEntity.ok(res);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    // 🟢 LẤY THÔNG TIN PROFILE + BOOKINGS + POSTS
    @GetMapping("/{userId}/profile")
    public ResponseEntity<?> getProfile(@PathVariable Long userId) {
        try {
            Map<String, Object> res = authService.getUserProfile(userId);
            return ResponseEntity.ok(res);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    // 🟢 CẬP NHẬT THÔNG TIN PROFILE
    @PutMapping("/{userId}/profile")
    public ResponseEntity<?> updateProfile(@PathVariable Long userId, @RequestBody UpdateProfileRequest request) {
        try {
            User user = authService.updateProfile(userId, request);
            return ResponseEntity.ok(Map.of("message", "Cập nhật hồ sơ thành công!", "user", user));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    // 🟢 ĐĂNG KÝ ADMIN
    @PostMapping("/admin/register")
    public ResponseEntity<?> registerAdmin(@RequestBody RegisterRequest request) {
        try {
            User admin = authService.registerAdmin(request);
            return ResponseEntity.ok(Map.of("message", "Đăng ký tài khoản Admin thành công!", "user", admin));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    // 🔴 BỔ SUNG ĐOẠN NÀY VÀO (BỊ THIẾU Ở CODE CỦA BẠN):
    @PostMapping("/admin/login")
    public ResponseEntity<?> loginAdmin(@RequestBody LoginRequest request) {
        try {
            Map<String, Object> res = authService.loginAdmin(request);
            return ResponseEntity.ok(res);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }
}