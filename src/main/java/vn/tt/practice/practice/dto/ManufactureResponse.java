package vn.tt.practice.practice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class ManufactureResponse {
    private UUID id;
    private String name;
    private String address;
}
