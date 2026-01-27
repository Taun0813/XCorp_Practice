package vn.tt.practice.practice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.tt.practice.practice.dto.ManufactureResponse;
import vn.tt.practice.practice.model.Manufacture;
import vn.tt.practice.practice.service.ManufactureService;

import java.util.UUID;

@RestController
@RequestMapping("/manufactures")
@RequiredArgsConstructor
public class ManufactureController {

    private final ManufactureService manufactureService;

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
    public Page<ManufactureResponse> getAllManufactures(@PageableDefault(size = 6) Pageable pageable) {

        return manufactureService.getAll(pageable);
    }

    @PostMapping("/delete/{id}")
    public ResponseEntity<String> deleteManufacture(@PathVariable UUID id) {
        String response = manufactureService.deleteManufacture(id);
        return ResponseEntity.ok(response);
    }


}
