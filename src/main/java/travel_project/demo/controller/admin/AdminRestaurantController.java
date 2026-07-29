package travel_project.demo.controller.admin;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import travel_project.demo.entity.Restaurant;
import travel_project.demo.entity.RestaurantDish;
import travel_project.demo.repository.RestaurantRepository;

import java.io.File;
import java.math.BigDecimal;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/admin/restaurants")
@CrossOrigin(originPatterns = "http://localhost:*", allowCredentials = "true")
public class AdminRestaurantController {

    private final RestaurantRepository restaurantRepository;

    public AdminRestaurantController(RestaurantRepository restaurantRepository) {
        this.restaurantRepository = restaurantRepository;
    }

    @GetMapping
    public ResponseEntity<List<Restaurant>> getAllRestaurants() {
        return ResponseEntity.ok(restaurantRepository.findByOrderByIdDesc());
    }

    // 🟢 API THÊM NHÀ HÀNG KÈM MULTIPART FILE UPLOAD CHO TỪNG MÓN ĂN
    @PostMapping
    public ResponseEntity<?> createRestaurant(
            @RequestParam("name") String name,
            @RequestParam("location") String location,
            @RequestParam("type") String type,
            @RequestParam(value = "description", required = false) String description,
            @RequestParam(value = "time", defaultValue = "08:00 - 22:00") String time,
            @RequestParam(value = "stars", defaultValue = "5") Integer stars,
            @RequestParam(value = "availableTables", defaultValue = "10") Integer availableTables,
            @RequestParam(value = "rating", defaultValue = "4.8") Double rating,
            @RequestParam(value = "imageFile", required = false) MultipartFile imageFile,
            @RequestParam(value = "dishesNames", required = false) List<String> dishesNames,
            @RequestParam(value = "dishesPrices", required = false) List<BigDecimal> dishesPrices,
            @RequestParam(value = "dishImageFiles", required = false) List<MultipartFile> dishImageFiles // 🟢 Mảng file ảnh từng món nhỏ
    ) {
        try {
            String finalImageUrl = null;

            // 1. Upload ảnh Banner Nhà hàng
            if (imageFile != null && !imageFile.isEmpty()) {
                String uploadDir = "uploads/restaurants/";
                File dir = new File(uploadDir);
                if (!dir.exists()) dir.mkdirs();

                String fileName = UUID.randomUUID().toString() + "_" + imageFile.getOriginalFilename();
                Path filePath = Paths.get(uploadDir + fileName);
                Files.copy(imageFile.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

                finalImageUrl = "http://localhost:8081/uploads/restaurants/" + fileName;
            }

            Restaurant restaurant = Restaurant.builder()
                    .name(name)
                    .location(location)
                    .type(type)
                    .description(description)
                    .image(finalImageUrl != null ? finalImageUrl : "https://images.unsplash.com/photo-1555396273-367ea4eb4db5")
                    .time(time)
                    .stars(stars)
                    .rating(rating)
                    .availableTables(availableTables)
                    .reviews(100)
                    .build();

            // 2. Upload file ảnh cho từng món ăn nhỏ
            List<RestaurantDish> dishes = new ArrayList<>();
            BigDecimal totalPrice = BigDecimal.ZERO;

            if (dishesNames != null && dishesPrices != null) {
                // Tạo thư mục lưu ảnh các món nhỏ
                String dishUploadDir = "uploads/dishes/";
                File dishDir = new File(dishUploadDir);
                if (!dishDir.exists()) dishDir.mkdirs();

                for (int i = 0; i < dishesNames.size(); i++) {
                    BigDecimal price = dishesPrices.get(i);
                    totalPrice = totalPrice.add(price);

                    String dishImgUrl = "https://images.unsplash.com/photo-1546069901-ba9599a7e63c";

                    // Kiểm tra xem món thứ i có gửi file ảnh lên không
                    if (dishImageFiles != null && i < dishImageFiles.size()) {
                        MultipartFile file = dishImageFiles.get(i);
                        if (file != null && !file.isEmpty()) {
                            String dishFileName = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
                            Path dishPath = Paths.get(dishUploadDir + dishFileName);
                            Files.copy(file.getInputStream(), dishPath, StandardCopyOption.REPLACE_EXISTING);
                            dishImgUrl = "http://localhost:8081/uploads/dishes/" + dishFileName;
                        }
                    }

                    RestaurantDish dish = RestaurantDish.builder()
                            .name(dishesNames.get(i))
                            .price(price)
                            .image(dishImgUrl)
                            .restaurant(restaurant)
                            .build();
                    dishes.add(dish);
                }
            }

            restaurant.setPrice(totalPrice);
            restaurant.setMenu(dishes);

            Restaurant saved = restaurantRepository.save(restaurant);
            return ResponseEntity.ok(Map.of("message", "Thêm nhà hàng thành công!", "restaurant", saved));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("message", "Lỗi: " + e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteRestaurant(@PathVariable Long id) {
        if (!restaurantRepository.existsById(id)) {
            return ResponseEntity.badRequest().body(Map.of("message", "Nhà hàng không tồn tại!"));
        }
        restaurantRepository.deleteById(id);
        return ResponseEntity.ok(Map.of("message", "Xóa nhà hàng thành công!"));
    }
}