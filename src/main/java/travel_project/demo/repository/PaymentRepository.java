package travel_project.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import travel_project.demo.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
}