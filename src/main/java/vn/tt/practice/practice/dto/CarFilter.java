package vn.tt.practice.practice.dto;


import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CarFilter {
    private String name;
    private String model;
    private UUID manufactureId;
    private String manufactureName;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate buyDateFrom;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate buyDateTo;
}
