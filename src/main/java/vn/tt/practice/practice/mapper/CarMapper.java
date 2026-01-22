package vn.tt.practice.practice.mapper;


import org.mapstruct.Mapper;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;
import vn.tt.practice.practice.dto.CarRequest;
import vn.tt.practice.practice.dto.CarResponse;
import vn.tt.practice.practice.model.Car;
import vn.tt.practice.practice.repository.ManufactureRepository;

@Mapper(componentModel = "spring")
public interface CarMapper {
    CarResponse toDto(Car entity);
    Car toEntity(CarResponse dto);
}
