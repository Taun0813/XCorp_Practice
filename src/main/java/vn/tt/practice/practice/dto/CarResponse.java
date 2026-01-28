package vn.tt.practice.practice.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
@Builder
public class CarResponse {
    private UUID id;
    private String name;
    private String model;
    private String nameManufacture;
    private LocalDate buyDate;
    private Long version;
}
