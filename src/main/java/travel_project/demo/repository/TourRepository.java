package travel_project.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import travel_project.demo.entity.Tour;
import java.util.List;

public interface TourRepository extends JpaRepository<Tour, Long> {
    List<Tour> findByOrderByIdDesc();
}