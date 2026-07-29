package travel_project.demo.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import travel_project.demo.dto.request.PaymentRequest;
import travel_project.demo.dto.response.PaymentResponse;
import travel_project.demo.entity.Booking;
import travel_project.demo.entity.Payment;
import travel_project.demo.repository.BookingRepository;
import travel_project.demo.repository.PaymentRepository;

import java.util.UUID;

@Service
public class PaymentService {

    private final BookingRepository bookingRepository;
    private final PaymentRepository paymentRepository;

    public PaymentService(BookingRepository bookingRepository, PaymentRepository paymentRepository) {
        this.bookingRepository = bookingRepository;
        this.paymentRepository = paymentRepository;
    }

    @Transactional
    public PaymentResponse processPayment(PaymentRequest request) {
        // 1. Kiểm tra đơn hàng có tồn tại không
        Booking booking = bookingRepository.findByBookingCode(request.getBookingCode())
                .orElse(null);

        // Nếu chưa có đơn hàng, tự động tạo đơn tạm thời để demo
        if (booking == null) {
            booking = new Booking();
            booking.setBookingCode(request.getBookingCode());
            booking.setBookingType(request.getBookingType() != null ? request.getBookingType() : "TOUR");
            booking.setUserId(request.getUserId());
            booking.setTourName(request.getTourName());
            booking.setTotalAmount(request.getAmount());

            // 🟢 GÁN TRỰC TIẾP CHUỖI STRING (KHÔNG CẦN LOCALDATE.PARSE)
            booking.setBookingDate(request.getBookingDate());
            booking.setCheckOutDate(request.getCheckOutDate());
            booking.setBookingTime(request.getBookingTime());
            booking.setGuests(request.getGuests());

            booking.setStatus("PENDING");
            booking = bookingRepository.save(booking);
        }

        // 2. Validate thông tin thẻ nếu phương thức là CARD
        if ("card".equalsIgnoreCase(request.getPaymentMethod())) {
            if (request.getCardNumber() == null || request.getCardNumber().trim().length() < 12) {
                return new PaymentResponse(false, "Số thẻ không hợp lệ!", null);
            }
        }

        // 3. Giả lập gọi Cổng Thanh Toán (Payment Gateway) -> Tạo Mã Giao Dịch
        String transactionId = "TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        // 4. Lưu vết giao dịch vào bảng `payments`
        Payment payment = new Payment();
        payment.setBooking(booking);
        payment.setPaymentMethod(request.getPaymentMethod() != null ? request.getPaymentMethod().toUpperCase() : "CARD");
        payment.setAmount(request.getAmount());
        payment.setTransactionId(transactionId);
        payment.setStatus("SUCCESS");
        paymentRepository.save(payment);

        // 5. Cập nhật trạng thái đơn hàng sang `PAID`
        booking.setStatus("PAID");
        bookingRepository.save(booking);

        return new PaymentResponse(true, "Thanh toán thành công!", transactionId);
    }
}