package travel_project.demo.controller.user;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import travel_project.demo.dto.request.TripRequest;
import travel_project.demo.service.TripPlannerService;

@RestController
@RequestMapping("/api/v1/planner")
@CrossOrigin(originPatterns = "http://localhost:*")
public class TripPlannerController {

    private final TripPlannerService tripPlannerService;

    public TripPlannerController(TripPlannerService tripPlannerService) {
        this.tripPlannerService = tripPlannerService;
    }

    @PostMapping("/generate")
    public ResponseEntity<?> generateItinerary(@RequestBody TripRequest request) {
        // Chuyển kiểu String -> Object để khớp với hàm trong Service
        Object result = tripPlannerService.generateItinerary(request);
        return ResponseEntity.ok(result);
    }
}