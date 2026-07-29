package travel_project.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import travel_project.demo.entity.Hotel;
import java.util.List;

public interface HotelRepository extends JpaRepository<Hotel, Long> {
    List<Hotel> findByOrderByIdDesc();
}