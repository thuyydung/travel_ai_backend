package travel_project.demo.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import travel_project.demo.dto.request.LoginRequest;
import travel_project.demo.dto.request.RegisterRequest;
import travel_project.demo.dto.request.UpdateProfileRequest;
import travel_project.demo.entity.Booking;
import travel_project.demo.entity.Post;
import travel_project.demo.entity.User;
import travel_project.demo.repository.BookingRepository;
import travel_project.demo.repository.PostRepository;
import travel_project.demo.repository.UserRepository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final BookingRepository bookingRepository;
    private final PostRepository postRepository;
    private final PasswordEncoder passwordEncoder;

    // Inject đầy đủ các repository cần thiết
    public AuthService(UserRepository userRepository,
                       BookingRepository bookingRepository,
                       PostRepository postRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.bookingRepository = bookingRepository;
        this.postRepository = postRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User register(RegisterRequest req) {
        if (userRepository.existsByEmail(req.getEmail())) {
            throw new RuntimeException("Email đã được sử dụng!");
        }

        User user = User.builder()
                .fullName(req.getFullName())
                .email(req.getEmail())
                .password(passwordEncoder.encode(req.getPassword()))
                .phone(req.getPhone())
                .role("USER")
                .avatar("https://i.pravatar.cc/150?u=" + req.getEmail())
                .build();

        return userRepository.save(user);
    }

    public Map<String, Object> login(LoginRequest req) {
        User user = userRepository.findByEmail(req.getEmail())
                .orElseThrow(() -> new RuntimeException("Email hoặc mật khẩu không chính xác!"));

        if (!passwordEncoder.matches(req.getPassword(), user.getPassword())) {
            throw new RuntimeException("Email hoặc mật khẩu không chính xác!");
        }

        Map<String, Object> response = new HashMap<>();
        response.put("id", user.getId());
        response.put("fullName", user.getFullName());
        response.put("email", user.getEmail());
        response.put("role", user.getRole());
        response.put("avatar", user.getAvatar());
        response.put("token", "fake-jwt-token-" + user.getId());

        return response;
    }

    public Map<String, Object> getUserProfile(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Người dùng không tồn tại!"));

        List<Booking> bookings = bookingRepository.findByUserIdOrderByIdDesc(userId);
        List<Post> posts = postRepository.findByAuthorOrderByIdDesc(user.getFullName());

        Map<String, Object> response = new HashMap<>();
        response.put("user", user);
        response.put("bookings", bookings);
        response.put("posts", posts);
        response.put("stats", Map.of(
                "totalBookings", bookings.size(),
                "totalPosts", posts.size()
        ));

        return response;
    }

    @Transactional
    public User updateProfile(Long userId, UpdateProfileRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Người dùng không tồn tại!"));

        String oldName = user.getFullName();

        if (request.getFullName() != null && !request.getFullName().trim().isEmpty()) {
            user.setFullName(request.getFullName());
        }
        if (request.getPhone() != null) {
            user.setPhone(request.getPhone());
        }
        if (request.getAvatar() != null) {
            user.setAvatar(request.getAvatar());
        }

        User updatedUser = userRepository.save(user);

        // Đồng bộ lại tên tác giả trong bảng posts nếu người dùng đổi tên
        if (request.getFullName() != null && !request.getFullName().equals(oldName)) {
            List<Post> posts = postRepository.findByAuthorOrderByIdDesc(oldName);
            for (Post post : posts) {
                post.setAuthor(request.getFullName());
            }
            postRepository.saveAll(posts);
        }

        return updatedUser;
    }

    public User registerAdmin(RegisterRequest req) { // 👈 Dùng chung RegisterRequest
        if (userRepository.existsByEmail(req.getEmail())) {
            throw new RuntimeException("Email đã được sử dụng!");
        }

        User admin = User.builder()
                .fullName(req.getFullName())
                .email(req.getEmail())
                .password(passwordEncoder.encode(req.getPassword()))
                .phone(req.getPhone())
                .role("ADMIN") // 🟢 Vẫn gán cứng vai trò ADMIN ở Backend
                .avatar("https://i.pravatar.cc/150?u=" + req.getEmail())
                .build();

        return userRepository.save(admin);
    }

    public Map<String, Object> loginAdmin(LoginRequest req) {
        User user = userRepository.findByEmail(req.getEmail())
                .orElseThrow(() -> new RuntimeException("Email hoặc mật khẩu không chính xác!"));

        if (!passwordEncoder.matches(req.getPassword(), user.getPassword())) {
            throw new RuntimeException("Email hoặc mật khẩu không chính xác!");
        }

        // Kiểm tra quyền ADMIN
        if (!"ADMIN".equalsIgnoreCase(user.getRole())) {
            throw new RuntimeException("Tài khoản của bạn không có quyền truy cập trang Quản trị!");
        }

        Map<String, Object> response = new HashMap<>();
        response.put("id", user.getId());
        response.put("fullName", user.getFullName());
        response.put("email", user.getEmail());
        response.put("role", user.getRole());
        response.put("avatar", user.getAvatar());
        response.put("token", "fake-jwt-token-admin-" + user.getId());

        return response;
    }
}