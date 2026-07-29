package travel_project.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import travel_project.demo.entity.Booking;

import java.util.List;
import java.util.Optional;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    Optional<Booking> findByBookingCode(String bookingCode);

    List<Booking> findByUserIdOrderByIdDesc(Long userId);

    List<Booking> findAllByOrderByIdDesc();

    List<Booking> findByOrderByIdDesc();
}