package travel_project.demo.controller.admin;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import travel_project.demo.entity.Hotel;
import travel_project.demo.repository.HotelRepository;

import java.io.File;
import java.math.BigDecimal;
import java.nio.file.*;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/admin/hotels")
@CrossOrigin(originPatterns = "http://localhost:*", allowCredentials = "true")
public class AdminHotelController {

    private final HotelRepository hotelRepository;

    public AdminHotelController(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }

    // 🟢 1. LẤY DANH SÁCH TẤT CẢ KHÁCH SẠN
    @GetMapping
    public ResponseEntity<List<Hotel>> getAllHotels() {
        return ResponseEntity.ok(hotelRepository.findByOrderByIdDesc());
    }

    // 🟢 2. API THÊM KHÁCH SẠN MỚI (BỔ SUNG TRƯỜNG roomsAvailable)
    @PostMapping
    public ResponseEntity<?> createHotel(
            @RequestParam("name") String name,
            @RequestParam("location") String location,
            @RequestParam("price") BigDecimal price,
            @RequestParam(value = "stars", defaultValue = "4") Integer stars,
            @RequestParam(value = "rating", defaultValue = "4.5") Double rating,
            @RequestParam(value = "reviews", defaultValue = "0") Integer reviews,
            @RequestParam(value = "roomsAvailable", defaultValue = "10") Integer roomsAvailable, // 🟢 THÊM SỐ PHÒNG
            @RequestParam(value = "tags", required = false) String tags,
            @RequestParam(value = "description", required = false) String description,
            @RequestParam(value = "imageUrl", required = false) String imageUrl,
            @RequestParam(value = "imageFile", required = false) MultipartFile imageFile
    ) {
        try {
            String finalImageUrl = imageUrl;

            // Xử lý upload file nếu có
            if (imageFile != null && !imageFile.isEmpty()) {
                String uploadDir = "uploads/hotels/";
                File dir = new File(uploadDir);
                if (!dir.exists()) dir.mkdirs();

                String fileName = UUID.randomUUID().toString() + "_" + imageFile.getOriginalFilename();
                Path filePath = Paths.get(uploadDir + fileName);
                Files.copy(imageFile.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

                finalImageUrl = "http://localhost:8081/uploads/hotels/" + fileName;
            }

            Hotel hotel = Hotel.builder()
                    .name(name)
                    .location(location)
                    .price(price)
                    .stars(stars)
                    .rating(rating)
                    .reviews(reviews)
                    .roomsAvailable(roomsAvailable) // 🟢 GÁN SỐ PHÒNG TRỐNG
                    .tags(tags)
                    .description(description)
                    .image(finalImageUrl != null && !finalImageUrl.isEmpty() ? finalImageUrl : "https://images.unsplash.com/photo-1566073771259-6a8506099945")
                    .build();

            Hotel savedHotel = hotelRepository.save(hotel);

            return ResponseEntity.ok(Map.of(
                    "message", "Thêm khách sạn thành công!",
                    "hotel", savedHotel
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("message", "Lỗi: " + e.getMessage()));
        }
    }

    // 🟢 3. XÓA KHÁCH SẠN
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteHotel(@PathVariable Long id) {
        if (!hotelRepository.existsById(id)) {
            return ResponseEntity.badRequest().body(Map.of("message", "Khách sạn không tồn tại!"));
        }
        hotelRepository.deleteById(id);
        return ResponseEntity.ok(Map.of("message", "Xóa khách sạn thành công!"));
    }

    // 🟢 4. HÀM TỰ ĐỘNG TRỪ SỐ PHÒNG KHI CÓ USER THANH TOÁN
    @PutMapping("/{id}/book-room")
    public ResponseEntity<?> bookRoom(@PathVariable Long id) {
        try {
            Hotel hotel = hotelRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Khách sạn không tồn tại!"));

            if (hotel.getRoomsAvailable() != null && hotel.getRoomsAvailable() > 0) {
                hotel.setRoomsAvailable(hotel.getRoomsAvailable() - 1);
                hotelRepository.save(hotel);
                return ResponseEntity.ok(Map.of("message", "Đặt phòng thành công! Đã trừ 1 phòng.", "roomsAvailable", hotel.getRoomsAvailable()));
            } else {
                return ResponseEntity.badRequest().body(Map.of("message", "Khách sạn này đã hết phòng!"));
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }
}