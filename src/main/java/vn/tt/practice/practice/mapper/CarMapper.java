package vn.tt.practice.practice.mapper;


import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import vn.tt.practice.practice.dto.CarResponse;
import vn.tt.practice.practice.model.Car;

@Mapper(componentModel = "spring")
public interface CarMapper {
    @Mapping(source = "manufacture.name", target = "nameManufacture")
    CarResponse toDto(Car entity);

    @Mapping(target = "manufacture", ignore = true)
    Car toEntity(CarResponse dto);
}
