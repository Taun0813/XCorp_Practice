package vn.tt.practice.practice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import vn.tt.practice.practice.dto.CarRequest;
import vn.tt.practice.practice.dto.CarResponse;
import vn.tt.practice.practice.mapper.CarMapper;
import vn.tt.practice.practice.model.Car;
import vn.tt.practice.practice.model.Manufacture;
import vn.tt.practice.practice.repository.CarRepository;
import vn.tt.practice.practice.repository.ManufactureRepository;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CarService {

    private final CarRepository carRepository;
    private final ManufactureRepository manufactureRepository;
    private final CarMapper carMapper;


    public CarResponse addCar(CarRequest carRequest) {

        CarResponse rp = CarResponse.builder()
                .name(carRequest.getName())
                .model(carRequest.getModel())
                .nameManufacture(manufactureRepository.findNamebyId(carRequest.getManufactureId()))
                .buyDate(carRequest.getBuyDate())
                .build();

        return carMapper.toDto(carRepository.save(carMapper.toEntity(rp)));
    }

    public void deleteCar(UUID id) {
        Car car = carRepository.findById(id).orElseThrow(() -> new RuntimeException("Car not found"));
        carRepository.delete(car);
    }

    public Page<CarResponse> getAllProducts(Pageable pageable) {
        return carRepository.findAll(pageable).map(carMapper::toDto);
    }

    public void editCar(UUID id, CarRequest carRequest) {
        try {
            Car existingCar = carRepository.findById(id).orElseThrow(() -> new RuntimeException("Car not found"));

            existingCar.setName(carRequest.getName());
            existingCar.setModel(carRequest.getModel());
            existingCar.setBuyDate(carRequest.getBuyDate());

            Manufacture manufacture = manufactureRepository.findById(carRequest.getManufactureId())
                                                            .orElseThrow(() -> new RuntimeException("Manufacture not found"));
            existingCar.setManufacture(manufacture);

            carRepository.save(existingCar);
        } catch (Exception e) {
            throw new RuntimeException("Error updating car: " + e.getMessage());
        }
    }

}
