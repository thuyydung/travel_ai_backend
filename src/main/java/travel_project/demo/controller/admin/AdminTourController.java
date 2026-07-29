package travel_project.demo.controller.admin;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import travel_project.demo.entity.Tour;
import travel_project.demo.repository.TourRepository;

import java.math.BigDecimal;
import java.util.Map;

@RestController
@CrossOrigin(originPatterns = "http://localhost:*", allowCredentials = "true")
public class AdminTourController {

    private final TourRepository tourRepository;

    public AdminTourController(TourRepository tourRepository) {
        this.tourRepository = tourRepository;
    }

    // 🟢 1. API NHẬN DỮ LIỆU DẠNG JSON (/api/v1/tours)
    @PostMapping("/api/v1/tours")
    public ResponseEntity<?> createTourJson(@RequestBody Tour tour) {
        try {
            if (tour.getAvailableTours() == null) {
                tour.setAvailableTours(10);
            }
            if (tour.getRating() == null) {
                tour.setRating(4.8);
            }
            Tour saved = tourRepository.save(tour);
            return ResponseEntity.ok(Map.of("success", true, "message", "Thêm Tour thành công!", "tour", saved));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body(Map.of("message", "Lỗi CSDL: " + e.getMessage()));
        }
    }

    // 🟢 2. API DỰ PHÒNG DÀNH CHO ADMIN (/api/v1/admin/tours)
    @PostMapping("/api/v1/admin/tours")
    public ResponseEntity<?> createTourAdmin(@RequestBody Tour tour) {
        return createTourJson(tour);
    }
}