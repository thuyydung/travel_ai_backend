package travel_project.demo.controller.user;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import travel_project.demo.entity.Post;
import travel_project.demo.service.PostService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/posts")
@CrossOrigin(originPatterns = "http://localhost:*") // Cho phép tất cả các cổng frontend localhost
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    // 1. API CHO ADMIN: Lấy tất cả bài viết (PENDING, APPROVED, REJECTED)
    @GetMapping("/admin/all")
    public ResponseEntity<List<Post>> getAllPostsForAdmin() {
        return ResponseEntity.ok(postService.getAllPostsForAdmin());
    }

    // 2. API CHO USER FEED: Chỉ lấy bài viết APPROVED
    @GetMapping
    public ResponseEntity<List<Post>> getApprovedPosts() {
        return ResponseEntity.ok(postService.getApprovedPostsForUser());
    }

    // 3. USER ĐĂNG BÀI: Tạo bài với status = PENDING
    // Trong PostController.java - Cập nhật phương thức createPost
    @PostMapping("/create")
    public ResponseEntity<Post> createPost(
            @RequestParam("content") String content,
            @RequestParam(value = "image", required = false) MultipartFile imageFile,
            @RequestParam(value = "author", required = false) String author,
            @RequestParam(value = "avatar", required = false) String avatar) {
        try {
            Post newPost = postService.createPost(content, imageFile, author, avatar);
            return ResponseEntity.ok(newPost);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // 4. ADMIN DUYỆT / TỪ CHỐI BÀI
    @PutMapping("/{id}/status")
    public ResponseEntity<Post> updateStatus(
            @PathVariable Long id,
            @RequestBody Map<String, String> body) {
        String status = body.get("status");
        return ResponseEntity.ok(postService.updatePostStatus(id, status));
    }

    // 5. ADMIN XÓA BÀI
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePost(@PathVariable Long id) {
        postService.deletePost(id);
        return ResponseEntity.noContent().build();
    }
}