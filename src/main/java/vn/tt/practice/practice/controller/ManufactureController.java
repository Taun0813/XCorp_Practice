package vn.tt.practice.practice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.tt.practice.practice.dto.ManufactureResponse;
import vn.tt.practice.practice.mapper.ManufactureMapper;
import vn.tt.practice.practice.model.Manufacture;
import vn.tt.practice.practice.service.ManufactureService;

import java.util.UUID;

@RestController
@RequestMapping("/manufactures")
@RequiredArgsConstructor
public class ManufactureController {

    private final ManufactureService manufactureService;
    private final ManufactureMapper manufactureMapper;

    @PostMapping("/add-manufacture")
    public ResponseEntity<ManufactureResponse> addManufacture(@RequestBody Manufacture manufacture) {
        return ResponseEntity.ok(manufactureService.addManufacture(manufacture));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ManufactureResponse> getManufacture(@PathVariable UUID id) {
        return ResponseEntity.ok(manufactureService.getManufacture(id));
    }

    @PatchMapping("/edit-manufacture/{id}")
    public ResponseEntity<ManufactureResponse> editManufacture(
            @PathVariable UUID id,
            @RequestBody Manufacture manufacture
    ) {
        return ResponseEntity.ok(manufactureService.updateManufacture(id, manufacture));
    }

    @GetMapping
    public Page<ManufactureResponse> getAllManufactures(@RequestParam(defaultValue = "0") int page,
                                                        @RequestParam(defaultValue = "6") int size,
                                                        @RequestParam(defaultValue = "name") String sortBy,

                                                        @RequestParam(defaultValue = "true") boolean ascending) {
        Sort sort = ascending ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return manufactureService.getAllManufacture(pageable);
    }

    @PostMapping("/delete/{id}")
    public ResponseEntity<String> deleteManufacture(@PathVariable UUID id) {
        String response = manufactureService.deleteManufacture(id);
        return ResponseEntity.ok(response);
    }


}
