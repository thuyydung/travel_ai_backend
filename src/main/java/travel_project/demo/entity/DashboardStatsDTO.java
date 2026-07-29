package travel_project.demo.entity;

import lombok.*;
import java.math.BigDecimal;
import java.util.List;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class DashboardStatsDTO {
    private long totalUsers;           // Tổng số user (role USER)
    private long totalBookings;        // Tổng số lượt đặt (bookings)
    private BigDecimal totalRevenue;   // Tổng doanh thu thực tế (chỉ tính status PAID / COMPLETED)
    private double growthRate;         // Tỷ lệ tăng trưởng %

    private List<RevenueChartDTO> revenueChart;  // Biểu đồ doanh thu
    private List<PopularDestinationDTO> topDestinations; // Top dịch vụ/địa điểm
    private List<RecentActivityDTO> recentActivities;    // Hoạt động gần đây (Bookings mới nhất)

    @Getter @Setter @AllArgsConstructor @NoArgsConstructor @Builder
    public static class RevenueChartDTO {
        private String month;
        private BigDecimal revenue;
    }

    @Getter @Setter @AllArgsConstructor @NoArgsConstructor @Builder
    public static class PopularDestinationDTO {
        private String name;
        private String location;
        private long count;
    }

    @Getter @Setter @AllArgsConstructor @NoArgsConstructor @Builder
    public static class RecentActivityDTO {
        private String user;
        private String action;
        private String time;
        private String status; // completed, pending, cancelled
    }
}
