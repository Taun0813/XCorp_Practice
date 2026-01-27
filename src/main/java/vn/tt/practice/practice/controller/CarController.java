package vn.tt.practice.practice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.tt.practice.practice.dto.CarFilter;
import vn.tt.practice.practice.dto.CarRequest;
import vn.tt.practice.practice.dto.CarResponse;
import vn.tt.practice.practice.model.Car;
import vn.tt.practice.practice.service.CarService;

import java.util.ArrayList;
import java.util.Map;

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
    public Page<CarResponse> getAll(
            @PageableDefault(size = 6) Pageable pageable
    ) {
        return carService.getAll(pageable);
    }

    @PostMapping("/filter")
    public Page<CarResponse> filterCars(
            @PageableDefault(size = 6) Pageable pageable,
            @RequestBody(required = false) CarFilter filter
    ) {
        return carService.filterCars(pageable, filter);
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
