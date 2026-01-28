package vn.tt.practice.practice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import vn.tt.practice.practice.model.Manufacture;

import java.time.LocalDate;
import java.util.Date;
import java.util.UUID;

@Data
@AllArgsConstructor
public class CarRequest {
    private String name;
    private String model;
    private UUID manufactureId;
    private LocalDate buyDate;
    private Long version;
}
