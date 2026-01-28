package vn.tt.practice.practice.service;

import com.querydsl.core.BooleanBuilder;
import jakarta.persistence.OptimisticLockException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.ControllerAdvice;
import vn.tt.practice.practice.dto.CarFilter;
import vn.tt.practice.practice.dto.CarRequest;
import vn.tt.practice.practice.dto.CarResponse;
import vn.tt.practice.practice.mapper.CarMapper;
import vn.tt.practice.practice.model.Car;
import vn.tt.practice.practice.model.Manufacture;
import vn.tt.practice.practice.model.QCar;
import vn.tt.practice.practice.repository.CarRepository;
import vn.tt.practice.practice.repository.ManufactureRepository;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@ControllerAdvice
public class CarService {

    private final CarRepository carRepository;
    private final ManufactureRepository manufactureRepository;
    private final CarMapper carMapper;

    public Page<CarResponse> getAll(Pageable pageable) {
        return carRepository.findAll(pageable).map(carMapper::toDto);
    }

//    @Transactional(readOnly = true)
    public Page<CarResponse> filterCars(Pageable pageable,CarFilter filter) {
        QCar car = QCar.car;
        BooleanBuilder predicate = new BooleanBuilder();

        if (filter != null) {
            if (filter.getName() != null && !filter.getName().isEmpty()) {
                predicate.and(car.name.containsIgnoreCase(filter.getName()));
            }

            if (filter.getModel() != null && !filter.getModel().isEmpty()) {
                predicate.and(car.model.containsIgnoreCase(filter.getModel()));
            }

            if (filter.getManufactureId() != null) {
                predicate.and(car.manufacture.id.eq(filter.getManufactureId()));
            }

            if (filter.getManufactureName() != null && !filter.getManufactureName().isEmpty()) {
                predicate.and(car.manufacture.name.containsIgnoreCase(filter.getManufactureName()));
            }

            if (filter.getBuyDateFrom() != null) {
                predicate.and(car.buyDate.goe(filter.getBuyDateFrom()));
            }

            if (filter.getBuyDateTo() != null) {
                predicate.and(car.buyDate.loe(filter.getBuyDateTo()));
            }
        }

        return carRepository.findAll(predicate, pageable).map(carMapper::toDto);
    }


    public CarResponse addCar(CarRequest carRequest) {

        Car car = new Car();
        car.setName(carRequest.getName());
        car.setModel(carRequest.getModel());
        car.setManufacture(manufactureRepository.findById(carRequest.getManufactureId())
                .orElseThrow(() -> new NullPointerException("Manufacture not found") ));

        return carMapper.toDto(carRepository.save(car));
    }

    public void deleteCar(UUID id) {
        Car car = carRepository.findById(id).orElseThrow(() -> new RuntimeException("Car not found"));
        carRepository.delete(car);
    }

    @Transactional
    public void editCar(UUID id, CarRequest carRequest) {
        Car existingCar = carRepository.findById(id).orElseThrow(() -> new RuntimeException("Car not found"));

        if (carRequest.getVersion() == null) {
            throw new RuntimeException("Missing version");
        }
        if (!carRequest.getVersion().equals(existingCar.getVersion())) {
            throw new OptimisticLockException("Version conflict");
        }

        if (carRequest.getName() != null) {
            existingCar.setName(carRequest.getName());
        }
        if (carRequest.getModel() != null) {
            existingCar.setModel(carRequest.getModel());
        }
        if (carRequest.getBuyDate() != null) {
            existingCar.setBuyDate(carRequest.getBuyDate());
        }
        if (carRequest.getManufactureId() != null) {
            Manufacture manufacture = manufactureRepository.findById(carRequest.getManufactureId())
                    .orElseThrow(() -> new RuntimeException("Manufacture not found"));
            existingCar.setManufacture(manufacture);
        }

//        try { Thread.sleep(2000); } catch (InterruptedException ignored) {}
        carRepository.saveAndFlush(existingCar);
    }

}
