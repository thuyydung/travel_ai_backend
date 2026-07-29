package travel_project.demo.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "bookings")
@Data
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id")
    private Long userId;

    @Column(name = "booking_type")
    private String bookingType = "TOUR";

    @Column(name = "booking_code", nullable = false, unique = true)
    private String bookingCode;

    // 🟢 Chuyển sang String để nhận chuỗi "YYYY-MM-DD" an toàn 100%
    @Column(name = "booking_date")
    private String bookingDate;

    @Column(name = "check_out_date")
    private String checkOutDate;

    // 🟢 Chuyển sang String để nhận chuỗi "18:30" không bị lỗi format
    @Column(name = "booking_time")
    private String bookingTime;

    private String guests;

    @Column(name = "tour_name", nullable = false)
    private String tourName;

    @Column(name = "total_amount", nullable = false)
    private BigDecimal totalAmount;

    @Column(nullable = false)
    private String status = "PENDING";

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}