package travel_project.demo.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "hotels")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Hotel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String location;

    @Column(nullable = false)
    private BigDecimal price;

    private Double rating = 4.5;
    private Integer reviews = 0;
    private Integer stars = 4;

    private String tags;

    @Column(columnDefinition = "TEXT")
    private String image;

    @Column(columnDefinition = "TEXT")
    private String description;

    // 🟢 SỐ PHÒNG TRỐNG (Mặc định 10 phòng)
    @Column(name = "rooms_available")
    private Integer roomsAvailable = 10;

    // ❌ ĐÃ XÓA TRƯỜNG STATUS Ở ĐÂY

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;
}