package travel_project.demo.controller.user;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import travel_project.demo.entity.Booking;
import travel_project.demo.repository.BookingRepository;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/bookings")
@CrossOrigin(originPatterns = "http://localhost:*", allowCredentials = "true")
public class BookingController {

    private final BookingRepository bookingRepository;

    public BookingController(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    @PostMapping
    public ResponseEntity<?> createBooking(@RequestBody Booking booking) {
        try {
            System.out.println("=========================================");
            System.out.println(">>> Backend nhận đơn hàng: " + booking.getTourName());
            System.out.println(">>> Ngày: " + booking.getBookingDate() + " | Giờ: " + booking.getBookingTime());

            if (booking.getUserId() == null) {
                booking.setUserId(1L);
            }
            if (booking.getStatus() == null) {
                booking.setStatus("PAID");
            }

            // Lưu trực tiếp vào MySQL
            Booking saved = bookingRepository.save(booking);
            System.out.println(">>> ĐÃ LƯU THÀNH CÔNG VÀO MYSQL - ID: " + saved.getId());
            System.out.println("=========================================");

            return ResponseEntity.ok(Map.of(
                    "success", true,
                    "message", "Lưu đơn hàng thành công!",
                    "booking", saved
            ));
        } catch (Exception e) {
            System.err.println("❌ LỖI LƯU MYSQL: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.badRequest().body(Map.of("message", "Lỗi CSDL: " + e.getMessage()));
        }
    }
}