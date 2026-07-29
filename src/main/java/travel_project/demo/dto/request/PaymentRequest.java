package travel_project.demo.dto.request;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class PaymentRequest {
    private Long userId;
    private String bookingCode;
    private String bookingType; // TOUR, HOTEL, FOOD
    private String tourName;
    private BigDecimal amount;

    // 🟢 CÁC TRƯỜNG THÔNG TIN CHI TIẾT
    private String bookingDate;  // YYYY-MM-DD
    private String checkOutDate; // YYYY-MM-DD (Dùng cho Hotel)
    private String bookingTime;  // HH:mm (Dùng cho Food)
    private String guests;       // Số người / Số lượng

    // Thông tin thẻ
    private String paymentMethod;
    private String cardNumber;
    private String expiryDate;
    private String cvv;
}