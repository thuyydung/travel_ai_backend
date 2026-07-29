package travel_project.demo.controller.admin;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import travel_project.demo.entity.Booking;
import travel_project.demo.entity.DashboardStatsDTO;
import travel_project.demo.repository.BookingRepository;
import travel_project.demo.repository.UserRepository;

import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.util.*;

@RestController
@RequestMapping("/api/v1/admin/dashboard")
@CrossOrigin(originPatterns = "http://localhost:*", allowCredentials = "true")
public class AdminDashboardController {

    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;

    public AdminDashboardController(BookingRepository bookingRepository, UserRepository userRepository) {
        this.bookingRepository = bookingRepository;
        this.userRepository = userRepository;
    }

    @GetMapping("/stats")
    public ResponseEntity<DashboardStatsDTO> getDashboardStats() {
        // 1. Tổng số user (Lấy danh sách user theo role USER rồi lấy size)
        long totalUsers = userRepository.findByRole("USER").size();

        // 2. Tổng số bookings
        List<Booking> allBookings = bookingRepository.findAll();
        long totalBookings = allBookings.size();

        // 3. Tính tổng doanh thu (chỉ cộng đơn PAID, APPROVED hoặc COMPLETED)
        BigDecimal totalRevenue = allBookings.stream()
                .filter(b -> b.getStatus() != null &&
                        (b.getStatus().equalsIgnoreCase("PAID") ||
                                b.getStatus().equalsIgnoreCase("COMPLETED") ||
                                b.getStatus().equalsIgnoreCase("APPROVED")))
                .map(b -> b.getTotalAmount() != null ? b.getTotalAmount() : BigDecimal.ZERO)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // 4. Lấy 5 hoạt động gần đây nhất (Sắp xếp theo id giảm dần)
        List<Booking> recentBookings = bookingRepository.findByOrderByIdDesc();
        if (recentBookings.size() > 5) {
            recentBookings = recentBookings.subList(0, 5);
        }

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm dd/MM/yyyy");
        List<DashboardStatsDTO.RecentActivityDTO> activities = new ArrayList<>();

        for (Booking b : recentBookings) {
            // Tìm User theo userId trong Database
            String userName = "Khách hàng (ID: " + b.getUserId() + ")";
            if (b.getUserId() != null) {
                userName = userRepository.findById(b.getUserId())
                        .map(u -> u.getFullName() != null ? u.getFullName() : u.getEmail())
                        .orElse("Khách hàng (ID: " + b.getUserId() + ")");
            }

            String typeText = "TOUR".equalsIgnoreCase(b.getBookingType()) ? "tour" :
                    "HOTEL".equalsIgnoreCase(b.getBookingType()) ? "khách sạn" : "nhà hàng";

            String action = "Đã đặt " + typeText + ": " + (b.getTourName() != null ? b.getTourName() : "Dịch vụ du lịch");
            String timeStr = b.getCreatedAt() != null ? b.getCreatedAt().format(formatter) : "Vừa xong";

            String status = "pending";
            if ("PAID".equalsIgnoreCase(b.getStatus()) || "COMPLETED".equalsIgnoreCase(b.getStatus()) || "APPROVED".equalsIgnoreCase(b.getStatus())) {
                status = "completed";
            } else if ("CANCELLED".equalsIgnoreCase(b.getStatus())) {
                status = "cancelled";
            }

            activities.add(new DashboardStatsDTO.RecentActivityDTO(userName, action, timeStr, status));
        }

        // 5. Thống kê Top địa điểm/Dịch vụ được đặt nhiều nhất
        Map<String, Long> tourCountMap = new HashMap<>();
        for (Booking b : allBookings) {
            if (b.getTourName() != null && !b.getTourName().trim().isEmpty()) {
                tourCountMap.put(b.getTourName(), tourCountMap.getOrDefault(b.getTourName(), 0L) + 1);
            }
        }

        List<DashboardStatsDTO.PopularDestinationDTO> topDestinations = new ArrayList<>();
        tourCountMap.entrySet().stream()
                .sorted((e1, e2) -> Long.compare(e2.getValue(), e1.getValue()))
                .limit(4)
                .forEach(e -> topDestinations.add(new DashboardStatsDTO.PopularDestinationDTO(e.getKey(), "Việt Nam", e.getValue())));

        // 6. Dữ liệu Biểu đồ Doanh thu theo thời gian
        List<DashboardStatsDTO.RevenueChartDTO> chartData = List.of(
                new DashboardStatsDTO.RevenueChartDTO("T1", new BigDecimal("12000000")),
                new DashboardStatsDTO.RevenueChartDTO("T2", new BigDecimal("18000000")),
                new DashboardStatsDTO.RevenueChartDTO("T3", new BigDecimal("15000000")),
                new DashboardStatsDTO.RevenueChartDTO("T4", new BigDecimal("25000000")),
                new DashboardStatsDTO.RevenueChartDTO("T5", new BigDecimal("32000000")),
                new DashboardStatsDTO.RevenueChartDTO("T6", new BigDecimal("28000000")),
                new DashboardStatsDTO.RevenueChartDTO("T7", totalRevenue)
        );

        DashboardStatsDTO dto = DashboardStatsDTO.builder()
                .totalUsers(totalUsers)
                .totalBookings(totalBookings)
                .totalRevenue(totalRevenue)
                .growthRate(15.8)
                .revenueChart(chartData)
                .topDestinations(topDestinations)
                .recentActivities(activities)
                .build();

        return ResponseEntity.ok(dto);
    }
}