package vn.tt.practice.practice.mapper;

import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;
import vn.tt.practice.practice.dto.ManufactureResponse;
import vn.tt.practice.practice.model.Manufacture;
import vn.tt.practice.practice.service.ManufactureService;

@Mapper(componentModel = "spring")
public interface ManufactureMapper {

//    public ManufactureResponse toDto(Manufacture manufacture) {
//        return new ManufactureResponse(
//                manufacture.getId(),
//                manufacture.getName(),
//                manufacture.getAddress()
//        );
//    }
//
//    public Manufacture toEntity(ManufactureResponse manufactureResponse) {
//        Manufacture manufacture = new Manufacture();
//        manufacture.setId(manufactureResponse.getId());
//        manufacture.setName(manufactureResponse.getName());
//        return manufacture;
//    }

    ManufactureResponse toDto(Manufacture entity);
    Manufacture toEntity(ManufactureResponse dto);
}
