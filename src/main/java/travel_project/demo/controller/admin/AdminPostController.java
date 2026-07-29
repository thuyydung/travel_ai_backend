package travel_project.demo.controller.admin;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import travel_project.demo.entity.Post;
import travel_project.demo.repository.PostRepository;

import java.io.File;
import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/admin/posts")
@CrossOrigin(originPatterns = "http://localhost:*", allowCredentials = "true")
public class AdminPostController {

    private final PostRepository postRepository;

    public AdminPostController(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    // 🟢 THÊM BÀI VIẾT MỚI (HỖ TRỢ UPLOAD FILE ẢNH TRỰC TIẾP)
    @PostMapping
    public ResponseEntity<?> createPost(
            @RequestParam("title") String title,
            @RequestParam(value = "author", required = false) String author,
            @RequestParam(value = "category", required = false) String category,
            @RequestParam("content") String content,
            @RequestParam(value = "status", required = false) String status,
            @RequestParam(value = "image", required = false) MultipartFile imageFile
    ) {
        try {
            String imageUrl = "";

            // Xử lý lưu file ảnh nếu người dùng chọn file
            if (imageFile != null && !imageFile.isEmpty()) {
                // Thư mục lưu trữ ảnh
                String uploadDir = "uploads/posts/";
                File dir = new File(uploadDir);
                if (!dir.exists()) {
                    dir.mkdirs(); // Tạo thư mục nếu chưa có
                }

                // Đổi tên file ngẫu nhiên để tránh trùng tên
                String fileName = UUID.randomUUID().toString() + "_" + imageFile.getOriginalFilename();
                Path filePath = Paths.get(uploadDir + fileName);
                Files.copy(imageFile.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

                // Đường dẫn URL để hiển thị trên web
                imageUrl = "http://localhost:8081/uploads/posts/" + fileName;
            }

            // Chuẩn hóa trạng thái
            if (status == null || status.trim().isEmpty()) {
                status = "APPROVED";
            } else {
                status = status.toUpperCase();
            }

            Post post = Post.builder()
                    .title(title)
                    .author(author != null && !author.isEmpty() ? author : "Admin Quản trị")
                    .category(category)
                    .content(content)
                    .image(imageUrl)
                    .avatar("https://i.pravatar.cc/150?u=admin")
                    .time("Vừa xong")
                    .status(status)
                    .likes(0)
                    .shares(0)
                    .views(0)
                    .build();

            Post savedPost = postRepository.save(post);

            return ResponseEntity.ok(Map.of(
                    "message", "Thêm bài viết và tải ảnh lên thành công!",
                    "post", savedPost
            ));
        } catch (IOException e) {
            return ResponseEntity.badRequest().body(Map.of("message", "Lỗi lưu file ảnh: " + e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("message", "Lỗi: " + e.getMessage()));
        }
    }

    @GetMapping
    public ResponseEntity<List<Post>> getAllPosts() {
        return ResponseEntity.ok(postRepository.findAll());
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(@PathVariable Long id, @RequestBody Map<String, String> body) {
        try {
            Post post = postRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Bài viết không tồn tại!"));
            String newStatus = body.get("status");
            if (newStatus != null) {
                post.setStatus(newStatus.toUpperCase());
                postRepository.save(post);
            }
            return ResponseEntity.ok(post);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletePost(@PathVariable Long id) {
        try {
            if (!postRepository.existsById(id)) {
                return ResponseEntity.badRequest().body(Map.of("message", "Bài viết không tồn tại!"));
            }
            postRepository.deleteById(id);
            return ResponseEntity.ok(Map.of("message", "Xóa bài viết thành công!"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }
}