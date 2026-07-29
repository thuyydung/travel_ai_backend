package travel_project.demo.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "tours")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Tour {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String location;
    private BigDecimal price;
    private Double rating;
    private Integer reviews;
    private String duration;

    @Column(columnDefinition = "TEXT")
    private String image; // 🔴 ĐẢM BẢO CÓ DÒNG NÀY ĐỂ LƯU LINK ẢNH

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(columnDefinition = "TEXT")
    private String includes;

    @Column(name = "available_tours")
    private Integer availableTours;
}