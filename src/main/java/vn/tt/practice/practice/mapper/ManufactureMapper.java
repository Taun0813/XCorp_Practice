package vn.tt.practice.practice.mapper;

import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;
import vn.tt.practice.practice.dto.ManufactureResponse;
import vn.tt.practice.practice.model.Manufacture;
import vn.tt.practice.practice.service.ManufactureService;

@Mapper(componentModel = "spring")
public interface ManufactureMapper {
    ManufactureResponse toDto(Manufacture entity);
    Manufacture toEntity(ManufactureResponse dto);
}
