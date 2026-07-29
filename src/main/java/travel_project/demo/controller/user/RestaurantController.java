package travel_project.demo.controller.user;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import travel_project.demo.entity.Restaurant;
import travel_project.demo.repository.RestaurantRepository;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/restaurants")
@CrossOrigin(originPatterns = "http://localhost:*", allowCredentials = "true")
public class RestaurantController {

    private final RestaurantRepository restaurantRepository;

    public RestaurantController(RestaurantRepository restaurantRepository) {
        this.restaurantRepository = restaurantRepository;
    }

    // 🟢 1. LẤY TẤT CẢ NHÀ HÀNG CHO TRANG DANH SÁCH
    @GetMapping
    public ResponseEntity<List<Restaurant>> getAllRestaurants() {
        return ResponseEntity.ok(restaurantRepository.findByOrderByIdDesc());
    }

    // 🟢 2. LẤY CHI TIẾT NHÀ HÀNG + THỰC ĐƠN THEO ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getRestaurantById(@PathVariable Long id) {
        return restaurantRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 🟢 3. TRỪ BỚT 1 BÀN KHI USER ĐẶT BÀN / THANH TOÁN THÀNH CÔNG
    @PutMapping("/{id}/book-table")
    public ResponseEntity<?> bookTable(@PathVariable Long id) {
        try {
            Restaurant restaurant = restaurantRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Nhà hàng không tồn tại!"));

            if (restaurant.getAvailableTables() != null && restaurant.getAvailableTables() > 0) {
                restaurant.setAvailableTables(restaurant.getAvailableTables() - 1);
                restaurantRepository.save(restaurant);
                return ResponseEntity.ok(Map.of(
                        "message", "Đặt bàn thành công!",
                        "availableTables", restaurant.getAvailableTables()
                ));
            } else {
                return ResponseEntity.badRequest().body(Map.of("message", "Nhà hàng này hiện đã hết bàn trống!"));
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }
}