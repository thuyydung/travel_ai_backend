package travel_project.demo.controller.admin;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import travel_project.demo.entity.Booking;
import travel_project.demo.repository.BookingRepository;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/admin/bookings")
@CrossOrigin(originPatterns = "http://localhost:*", allowCredentials = "true")
public class AdminBookingController {

    private final BookingRepository bookingRepository;

    public AdminBookingController(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    // 🟢 1. LẤY TẤT CẢ ĐƠN BOOKING TỪ DATABASE (MỚI NHẤT LÊN ĐẦU)
    @GetMapping
    public ResponseEntity<List<Booking>> getAllBookings() {
        return ResponseEntity.ok(bookingRepository.findAllByOrderByIdDesc());
    }

    // 🟢 2. CẬP NHẬT TRẠNG THÁI BOOKING (PENDING, PAID/CONFIRMED, REJECTED, COMPLETED)
    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateBookingStatus(@PathVariable Long id, @RequestBody Map<String, String> body) {
        try {
            Booking booking = bookingRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Đơn đặt hàng không tồn tại!"));

            String newStatus = body.get("status");
            if (newStatus != null) {
                booking.setStatus(newStatus.toUpperCase());
                bookingRepository.save(booking);
            }

            return ResponseEntity.ok(Map.of("message", "Cập nhật trạng thái thành công!", "booking", booking));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }
}