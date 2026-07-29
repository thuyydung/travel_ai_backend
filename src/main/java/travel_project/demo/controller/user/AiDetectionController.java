package travel_project.demo.controller.user;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import travel_project.demo.service.AiDetectionService;

@RestController
@RequestMapping("/api/v1/user/ai")
@CrossOrigin(origins = "http://localhost:5173") // <-- THÊM DÒNG NÀY VÀO ĐỂ MỞ CỔNG CHO REACT GỌI
public class AiDetectionController {

    private final AiDetectionService aiDetectionService;

    public AiDetectionController(AiDetectionService aiDetectionService) {
        this.aiDetectionService = aiDetectionService;
    }

    @PostMapping("/detect-landmark")
    public ResponseEntity<?> detectLandmark(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            return ResponseEntity.badRequest().body("Vui lòng gửi file ảnh!");
        }
        var response = aiDetectionService.detectLandmark(file);
        return ResponseEntity.ok(response);
    }
}
