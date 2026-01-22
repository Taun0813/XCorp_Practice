package vn.tt.practice.practice.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ManufactureRequest {
    private String name;
    private String address;
}
