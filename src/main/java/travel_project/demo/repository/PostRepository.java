package travel_project.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import travel_project.demo.entity.Post;
import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {
    List<Post> findAllByOrderByIdDesc();

    // Tìm bài viết đã được duyệt để hiển thị ở trang Feed người dùng
    List<Post> findByStatusOrderByIdDesc(String status);

    List<Post> findByAuthorOrderByIdDesc(String author);


}
