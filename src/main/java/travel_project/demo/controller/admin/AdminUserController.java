package travel_project.demo.controller.admin;

import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import travel_project.demo.dto.request.RegisterRequest;
import travel_project.demo.entity.User;
import travel_project.demo.repository.UserRepository;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/admin/users")
@CrossOrigin(originPatterns = "http://localhost:*", allowCredentials = "true")
public class AdminUserController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminUserController(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // 🟢 1. LẤY TẤT CẢ USER (ROLE = USER)
    @GetMapping
    public ResponseEntity<?> getAllUsers() {
        return ResponseEntity.ok(userRepository.findByRole("USER"));
    }

    // 🟢 2. THÊM NGƯỜI DÙNG MỚI BỞI ADMIN
    @PostMapping
    public ResponseEntity<?> createUser(@RequestBody RegisterRequest request) {
        try {
            if (userRepository.existsByEmail(request.getEmail())) {
                return ResponseEntity.badRequest().body(Map.of("message", "Email này đã tồn tại trong hệ thống!"));
            }

            User user = User.builder()
                    .fullName(request.getFullName())
                    .email(request.getEmail())
                    .phone(request.getPhone())
                    .password(passwordEncoder.encode(request.getPassword()))
                    .role("USER") // Mặc định gán vai trò USER
                    .avatar("https://i.pravatar.cc/150?u=" + request.getEmail())
                    .build();

            User savedUser = userRepository.save(user);

            return ResponseEntity.ok(Map.of(
                    "message", "Thêm người dùng thành công!",
                    "user", savedUser
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }
}