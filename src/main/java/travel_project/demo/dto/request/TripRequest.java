package travel_project.demo.dto.request;

import lombok.Data;

@Data
public class TripRequest {
    private String destination;
    private Integer days;
    private Long budget;
}