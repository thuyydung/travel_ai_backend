package travel_project.demo.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "restaurants")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Restaurant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String location;

    @Column(nullable = false)
    private String type; // Hải sản, Món Việt, BBQ...

    private BigDecimal price; // Giá gói menu
    private Double rating = 4.5;
    private Integer reviews = 0;
    private Integer stars = 5;
    private String time;

    @Column(columnDefinition = "TEXT")
    private String image;

    @Column(columnDefinition = "TEXT")
    private String description;

    // 🟢 Số bàn còn trống (0 = Hết bàn)
    @Column(name = "available_tables")
    private Integer availableTables = 10;

    // Quan hệ 1 - N với danh sách món ăn
    @OneToMany(mappedBy = "restaurant", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<RestaurantDish> menu;

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;
}