package travel_project.demo.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import travel_project.demo.entity.Post;
import travel_project.demo.repository.PostRepository;

import java.io.File;
import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import travel_project.demo.entity.Post;
import travel_project.demo.repository.PostRepository;

import java.io.File;
import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.UUID;

@Service
public class PostService {

    private final PostRepository postRepository;
    private final String UPLOAD_DIR = "uploads/posts/";

    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
        File dir = new File(UPLOAD_DIR);
        if (!dir.exists()) dir.mkdirs();
    }

    // Lấy tất cả bài viết (dùng cho Admin)
    public List<Post> getAllPostsForAdmin() {
        return postRepository.findAllByOrderByIdDesc();
    }

    // Lấy chỉ bài viết ĐÃ DUYỆT (dùng cho trang Feed người dùng)
    public List<Post> getApprovedPostsForUser() {
        return postRepository.findByStatusOrderByIdDesc("APPROVED");
    }

    // Người dùng tạo bài mới -> Mặc định là PENDING (Chờ duyệt)
    // Trong PostService.java - Cập nhật phương thức createPost
    // Trong PostService.java
    public Post createPost(String content, MultipartFile imageFile, String author, String avatar) throws IOException {
        String imageUrl = null;

        if (imageFile != null && !imageFile.isEmpty()) {
            String fileName = UUID.randomUUID() + "_" + imageFile.getOriginalFilename();
            Path filePath = Paths.get(UPLOAD_DIR + fileName);
            Files.copy(imageFile.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
            imageUrl = "http://localhost:8081/uploads/posts/" + fileName;
        }

        String title = content.length() > 50 ? content.substring(0, 50) + "..." : content;

        // Lấy tên gửi lên từ React, nếu không có mới dùng tên mặc định
        String finalAuthor = (author != null && !author.isBlank()) ? author : "Người dùng Demo";
        String finalAvatar = (avatar != null && !avatar.isBlank()) ? avatar : "https://i.pravatar.cc/150";

        Post post = Post.builder()
                .title(title)
                .author(finalAuthor) // Ghi vào author
                .user(finalAuthor)   // Ghi vào user
                .avatar(finalAvatar)
                .category("Cẩm nang du lịch")
                .time("Vừa xong")
                .content(content)
                .image(imageUrl)
                .status("PENDING")
                .likes(0)
                .views(0)
                .shares(0)
                .build();

        return postRepository.save(post);
    }

    // Admin duyệt hoặc từ chối bài viết
    public Post updatePostStatus(Long id, String status) {
        Post post = postRepository.findById(id).orElseThrow();
        post.setStatus(status.toUpperCase());
        return postRepository.save(post);
    }

    // Admin xóa bài viết
    public void deletePost(Long id) {
        postRepository.deleteById(id);
    }
}