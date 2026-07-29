package travel_project.demo.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "posts")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String author;
    private String user;
    private String category;
    private String avatar;
    private String time;

    @Column(columnDefinition = "TEXT")
    private String content;

    // 🟢 THÊM DÒNG NÀY ĐỂ MỞ RỘNG ĐỘ DÀI CHO CỘT IMAGE
    @Column(columnDefinition = "TEXT")
    private String image;

    private Integer likes = 0;
    private Integer shares = 0;
    private Integer views = 0;

    @Column(nullable = false)
    private String status = "PENDING";

    private String date;
}