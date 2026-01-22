package vn.tt.practice.practice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.tt.practice.practice.dto.CarRequest;
import vn.tt.practice.practice.dto.CarResponse;
import vn.tt.practice.practice.model.Car;
import vn.tt.practice.practice.service.CarService;

@RestController
@RequestMapping("/cars")
@RequiredArgsConstructor
public class CarController {

    private final CarService carService;

    @PostMapping("/add-car")
    public ResponseEntity<CarResponse> addCar(@RequestBody CarRequest carRequest) {
        return ResponseEntity.ok(carService.addCar(carRequest));
    }

    @GetMapping
    public Page<CarResponse> getAllCars(@RequestParam(defaultValue = "0") int page,
                                @RequestParam(defaultValue = "6") int size,
                                @RequestParam(defaultValue = "name") String sortBy,
                                @RequestParam(defaultValue = "true") boolean ascending) {
        Sort sort;
        if (ascending) {
            sort = Sort.by(sortBy).ascending();
        } else {
            sort = Sort.by(sortBy).descending();
        }
        Pageable pageable = PageRequest.of(page, size, sort);

        return carService.getAllProducts(pageable);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteCar(@PathVariable("id") java.util.UUID id) {
        carService.deleteCar(id);
        return ResponseEntity.ok("Car deleted successfully");
    }

    @PatchMapping("/edit")
    public ResponseEntity<String> editCar(@RequestParam("id") java.util.UUID id, @RequestBody CarRequest carRequest) {
        carService.editCar(id, carRequest);
        return ResponseEntity.ok("Car edited successfully");
    }
}
