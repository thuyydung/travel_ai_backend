package travel_project.demo.controller.user;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import travel_project.demo.entity.Hotel;
import travel_project.demo.repository.HotelRepository;

import java.util.List;

@RestController
@RequestMapping("/api/v1/hotels")
@CrossOrigin(originPatterns = "http://localhost:*", allowCredentials = "true")
public class HotelController {

    private final HotelRepository hotelRepository;

    public HotelController(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }

    // 🟢 1. LẤY TẤT CẢ KHÁCH SẠN CHO USER
    @GetMapping
    public ResponseEntity<List<Hotel>> getAllHotels() {
        return ResponseEntity.ok(hotelRepository.findByOrderByIdDesc());
    }

    // 🟢 2. LẤY CHI TIẾT KHÁCH SẠN THEO ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getHotelById(@PathVariable Long id) {
        return hotelRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}