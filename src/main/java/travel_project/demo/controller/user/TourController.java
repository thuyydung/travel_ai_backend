package travel_project.demo.controller.user;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import travel_project.demo.entity.Tour;
import travel_project.demo.repository.TourRepository;

import java.io.File;
import java.math.BigDecimal;
import java.nio.file.*;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/tours")
@CrossOrigin(originPatterns = "http://localhost:*", allowCredentials = "true")
public class TourController {

    private final TourRepository tourRepository;

    public TourController(TourRepository tourRepository) {
        this.tourRepository = tourRepository;
    }

    // 1. Lấy tất cả danh sách Tour
    @GetMapping
    public ResponseEntity<List<Tour>> getAllTours() {
        return ResponseEntity.ok(tourRepository.findAll());
    }

    // 2. Lấy chi tiết 1 Tour
    @GetMapping("/{id}")
    public ResponseEntity<?> getTourById(@PathVariable Long id) {
        Tour tour = tourRepository.findById(id).orElse(null);
        if (tour == null) {
            return ResponseEntity.badRequest().body(Map.of("message", "Không tìm thấy Tour!"));
        }
        return ResponseEntity.ok(tour);
    }

    // 3. Trừ 1 chỗ tour khi thanh toán thành công
    @PutMapping("/{id}/book-tour")
    public ResponseEntity<?> bookTourSlot(@PathVariable Long id) {
        Tour tour = tourRepository.findById(id).orElse(null);
        if (tour != null && tour.getAvailableTours() != null && tour.getAvailableTours() > 0) {
            tour.setAvailableTours(tour.getAvailableTours() - 1);
            tourRepository.save(tour);
            return ResponseEntity.ok(Map.of("message", "Đã cập nhật số lượng chỗ còn lại"));
        }
        return ResponseEntity.badRequest().body(Map.of("message", "Tour đã hết chỗ!"));
    }

    // 4. Xử lý Upload hình ảnh từ máy tính
    @PostMapping("/upload")
    public ResponseEntity<?> createTourWithUpload(
            @RequestParam("name") String name,
            @RequestParam("location") String location,
            @RequestParam("price") BigDecimal price,
            @RequestParam(value = "duration", defaultValue = "1 ngày") String duration,
            @RequestParam(value = "rating", defaultValue = "4.8") Double rating,
            @RequestParam(value = "reviews", defaultValue = "100") Integer reviews,
            @RequestParam(value = "availableTours", defaultValue = "10") Integer availableTours,
            @RequestParam(value = "description", required = false) String description,
            @RequestParam(value = "includes", required = false) String includes,
            @RequestParam(value = "imageFile", required = false) MultipartFile imageFile
    ) {
        try {
            String imageUrl = "https://images.unsplash.com/photo-1528127269322-539801943592";

            if (imageFile != null && !imageFile.isEmpty()) {
                String uploadDir = "uploads/tours/";
                File dir = new File(uploadDir);
                if (!dir.exists()) {
                    dir.mkdirs();
                }

                String fileName = UUID.randomUUID().toString() + "_" + imageFile.getOriginalFilename();
                Path filePath = Paths.get(uploadDir + fileName);
                Files.copy(imageFile.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

                imageUrl = "http://localhost:8081/uploads/tours/" + fileName;
            }

            Tour tour = Tour.builder()
                    .name(name)
                    .location(location)
                    .price(price)
                    .duration(duration)
                    .rating(rating)
                    .reviews(reviews)
                    .availableTours(availableTours)
                    .description(description)
                    .includes(includes)
                    .image(imageUrl)
                    .build();

            Tour saved = tourRepository.save(tour);
            return ResponseEntity.ok(Map.of("success", true, "message", "Thêm Tour thành công!", "tour", saved));

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body(Map.of("message", "Lỗi lưu file: " + e.getMessage()));
        }
    }

    // 🔴 5. BỔ SUNG HÀM XÓA TOUR THEO ID (ĐỂ SỬA LỖI 405 DELETE)
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTour(@PathVariable Long id) {
        if (!tourRepository.existsById(id)) {
            return ResponseEntity.badRequest().body(Map.of("message", "Tour không tồn tại!"));
        }
        tourRepository.deleteById(id);
        return ResponseEntity.ok(Map.of("success", true, "message", "Xóa tour thành công!"));
    }
}