package travel_project.demo.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import travel_project.demo.dto.request.TripRequest;

import java.util.*;

@Service
public class TripPlannerService {

    @Value("${google.vision.api.key}")
    private String visionApiKey;

    // Database nhỏ lưu sẵn điểm check-in & quán ăn nổi tiếng thực tế
    private static final Map<String, List<String[]>> LOCATION_DATA = new HashMap<>();

    static {
        // --- DATA ĐÀ NẴNG ---
        LOCATION_DATA.put("da nang", List.of(
                new String[]{"07:30", "Mì Quảng Bà Mua / Mì Quảng 1A", "Thưởng thức bữa sáng Mì Quảng chuẩn vị Đà Thành (Tôm thịt, cá lóc hoặc gà)."},
                new String[]{"09:00", "Bán Đảo Sơn Trà & Chùa Linh Ứng", "Check-in tượng Phật Bà cao nhất Việt Nam và ngắm toàn cảnh biển Đà Nẵng từ trên cao."},
                new String[]{"11:30", "Bánh Tráng Thịt Heo Trần", "Ăn trưa với món bánh tráng cuốn thịt heo 2 đầu da và mắm nêm đậm đà."},
                new String[]{"14:30", "Khu du lịch Bà Nà Hills", "Đi cáp treo, check-in Cầu Vàng (Golden Bridge) huyền thoại và Làng Pháp cổ kính."},
                new String[]{"18:00", "Hải Sản Năm Đảnh / Cua Biển Quán", "Thưởng thức tiệc hải sản tươi sống giá bình dân nức tiếng Đà Nẵng."},
                new String[]{"20:00", "Cầu Rồng & Cầu Tình Yêu", "Tản bộ ven sông Hàn, chụp ảnh Cầu Tình Yêu và xem Cầu Rồng phun lửa/nước (cuối tuần)."},

                // Ngày 2
                new String[]{"08:00", "Bún Chả Cá Hòn / Bún Chả Cá Nguyễn Chí Thanh", "Ăn sáng bún chả cá thơm ngon kèm rau sống cọng nhỏ."},
                new String[]{"09:30", "Biển Mỹ Khê", "Tắm biển, chụp ảnh check-in tại một trong những bãi biển đẹp nhất hành tinh."},
                new String[]{"12:00", "Cơm Niêu Trúc Lâm Viên", "Thưởng thức bữa trưa đậm chất Việt Nam với cơm niêu đập xèo xèo."},
                new String[]{"15:00", "Ngũ Hành Sơn & Động Huyền Không", "Khám phá 5 ngọn núi đá vôi tuyệt đẹp và các ngôi chùa cổ bí ẩn trong hang động."},
                new String[]{"18:30", "Bánh Xèo Bà Bắt / Bánh Xèo Tôm nhảy Cô Ba", "Thưởng thức bánh xèo giòn rụm cuốn bánh tráng thịt nướng."},
                new String[]{"20:30", "Chợ Đêm Sơn Trà", "Dạo chợ đêm mua quà lưu niệm, ăn vặt kem bơ Cô Cúc."}
        ));

        // --- DATA HỘI AN ---
        LOCATION_DATA.put("hoi an", List.of(
                new String[]{"08:00", "Bánh Mì Phượng / Bánh Mì Madam Khánh", "Thưởng thức 'loại bánh mì ngon nhất thế giới' kèm cà phê sáng."},
                new String[]{"09:30", "Phố Cổ Hội An & Chùa Cầu", "Tản bộ check-in Chùa Cầu, các hẻm tường vàng huyền thoại và nhà cổ Tấn Ký."},
                new String[]{"12:00", "Cơm Gà Bà Buối / Cơm Gà Xí", "Thưởng thức cơm gà xé đậm đà, hạt cơm vàng ươm thơm nức."},
                new String[]{"14:30", "Faifo Coffee Rooftop", "Ngồi cà phê tầng thượng ngắm trọn vẹn mái nhà gạch âm dương phố cổ từ trên cao."},
                new String[]{"16:30", "Rừng Dừa Bảy Mẫu (Cẩm Thanh)", "Trải nghiệm đi thuyền thúng chèo qua rừng dừa và xem múa thúng xoay tròn."},
                new String[]{"18:30", "Cao Lầu Thanh / Cao Lầu Không Gian Xanh", "Ăn tối món Cao Lầu truyền thống đặc sản duy nhất có tại Hội An."},
                new String[]{"20:00", "Thả Đèn Hoa Đăng Sông Hoài", "Đi thuyền gỗ trên sông Hoài và tự tay thả đèn hoa đăng lung linh cầu may mắn."}
        ));

        // --- DATA HÀ NỘI ---
        LOCATION_DATA.put("ha noi", List.of(
                new String[]{"07:30", "Phở Thìn Bờ Hồ / Phở Lý Quốc Sư", "Ăn sáng bát phở bò gia truyền nóng hổi thơm phức kèm quẩy giòn."},
                new String[]{"09:00", "Hồ Hoàn Kiếm & Đền Ngọc Sơn", "Dạo quanh Hồ Gươm, check-in Tháp Rùa và Cầu Thê Húc màu đỏ son."},
                new String[]{"11:30", "Bún Chả Cửa Đông / Bún Chả Hương Liên", "Thưởng thức bún chả nướng than hoa thơm lừng."},
                new String[]{"14:00", "Văn Miếu - Quốc Tử Giám", "Tham quan trường đại học đầu tiên của Việt Nam và chụp ảnh áo dài."},
                new String[]{"16:00", "Cà Phê Giảng (Cà Phê Trứng)", "Thưởng thức món Cà phê trứng béo ngậy nức tiếng Hà Nội."},
                new String[]{"18:30", "Chả Cả La Vọng / Chả Cá Thăng Long", "Ăn tối chả cá lăng xèo xèo trên chảo kèm mắm tôm chuẩn vị."},
                new String[]{"20:30", "Phố Cổ & Phố Tạ Hiện", "Dạo phố đi bộ đêm và hòa mình vào không khí sôi động tại phố Tây Tạ Hiện."}
        ));
    }

    public Object generateItinerary(TripRequest request) {
        String rawDestination = (request.getDestination() != null && !request.getDestination().isBlank())
                ? request.getDestination().trim()
                : "Đà Nẵng";
        int days = (request.getDays() != null && request.getDays() > 0) ? request.getDays() : 3;

        System.out.println(">>> [DEBUG] Dang sinh lich trinh chi tiet cho: " + rawDestination);

        // Chuẩn hóa tên để so sánh trong Database
        String key = removeDiacritics(rawDestination.toLowerCase());

        List<String[]> activitiesPool = null;
        for (String dbKey : LOCATION_DATA.keySet()) {
            if (key.contains(dbKey) || dbKey.contains(key)) {
                activitiesPool = LOCATION_DATA.get(dbKey);
                break;
            }
        }

        // Nếu điểm đến chưa có trong database, dùng bộ gợi ý đa năng nhưng thực tế
        if (activitiesPool == null) {
            activitiesPool = generateGenericPool(rawDestination);
        }

        List<Map<String, Object>> itinerary = new ArrayList<>();
        int poolSize = activitiesPool.size();
        int activityIndex = 0;

        for (int day = 1; day <= days; day++) {
            Map<String, Object> dayMap = new HashMap<>();
            dayMap.put("day", day);
            dayMap.put("title", "Ngày " + day + ": Trải nghiệm & Khám phá " + rawDestination);

            List<Map<String, String>> events = new ArrayList<>();

            // Mỗi ngày chọn 3-4 hoạt động từ pool sao cho không lặp
            for (int k = 0; k < 4; k++) {
                String[] act = activitiesPool.get(activityIndex % poolSize);
                Map<String, String> event = new HashMap<>();
                event.put("time", act[0]);
                event.put("location", act[1]);
                event.put("activity", act[2]);
                events.add(event);

                activityIndex++;
            }

            dayMap.put("events", events);
            itinerary.add(dayMap);
        }

        return itinerary;
    }

    // Bộ dữ liệu linh hoạt cho các tỉnh/thành phố khác
    private List<String[]> generateGenericPool(String dest) {
        return List.of(
                new String[]{"07:30", "Quán Đặc Sản Sáng " + dest, "Ăn sáng món điểm nhấn địa phương và thưởng thức cà phê ngắm phố."},
                new String[]{"09:00", "Danh Thắng Biểu Tượng " + dest, "Check-in điểm tham quan nổi tiếng nhất tại " + dest + " để chụp ảnh kỷ niệm."},
                new String[]{"11:30", "Nhà Hàng Ẩm Thực Địa Phương", "Ăn trưa thưởng thức các món ăn tươi ngon chuẩn vị."},
                new String[]{"14:30", "Khu Du Lịch / Bãi Biển / Đồi Cảnh", "Khám phá thiên nhiên, trải nghiệm các hoạt động vui chơi giải trí ngoài trời."},
                new String[]{"17:00", "Điểm Ngắm Hoàng Hôn " + dest, "Thư giãn, thưởng thức nước ép/cà phê và ngắm hoàng hôn buông xuống."},
                new String[]{"18:30", "Quán Hải Sản / Đặc Sản Tối", "Thưởng thức tiệc tối ẩm thực phong phú cùng gia đình và bạn bè."},
                new String[]{"20:30", "Chợ Đêm / Phố Đi Bộ " + dest, "Dạo dạo phố đêm, mua sắm đồ lưu niệm và ăn vặt đường phố."}
        );
    }

    // Hàm bỏ dấu tiếng Việt để so sánh chuỗi
    private String removeDiacritics(String str) {
        String nfdNormalizedString = java.text.Normalizer.normalize(str, java.text.Normalizer.Form.NFD);
        java.util.regex.Pattern pattern = java.util.regex.Pattern.compile("\\p{InCombiningDiacriticalMarks}+");
        return pattern.matcher(nfdNormalizedString).replaceAll("").replace('đ', 'd').replace('Đ', 'D');
    }
}