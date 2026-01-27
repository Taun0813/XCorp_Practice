package vn.tt.practice.practice.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import vn.tt.practice.practice.dto.CarResponse;
import vn.tt.practice.practice.dto.ManufactureResponse;
import vn.tt.practice.practice.mapper.ManufactureMapper;
import vn.tt.practice.practice.model.Manufacture;
import vn.tt.practice.practice.repository.ManufactureRepository;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ManufactureService {
    private final ManufactureRepository manufactureRepository;
    private final ManufactureMapper manufactureMapper;

    public ManufactureResponse addManufacture(Manufacture manufacture) {
        try {
            if (manufacture.getName() == null || manufacture.getName().isEmpty()) {
                throw new IllegalArgumentException("Manufacture name cannot be null or empty");
            } else {
                if (manufactureRepository.existsByName(manufacture.getName())) {
                    throw new IllegalArgumentException("Manufacture with the same name already exists");
                } else {
                    return manufactureMapper.toDto(manufactureRepository.save(manufacture));
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to add manufacture: " + e.getMessage());
        }
    }

    public ManufactureResponse updateManufacture(UUID id, Manufacture manufacture) {
        try {
            if (manufactureRepository.findById(id).isEmpty()) {
                throw new EntityNotFoundException("Manufacture not found");
            } else {
                Manufacture newManufacture = manufactureRepository.findById(id).get();
                newManufacture.setName(manufacture.getName());
                newManufacture.setAddress(manufacture.getAddress());
                manufactureRepository.save(newManufacture);
                return manufactureMapper.toDto(newManufacture);
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to update manufacture: " + e.getMessage());
        }
    }

    public Page<ManufactureResponse> getAll(Pageable pageable) {
        return manufactureRepository.findAll(pageable).map(manufactureMapper::toDto);
    }

    public ManufactureResponse getManufacture(UUID id) {
        Manufacture manufacture = manufactureRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Manufacture not found"));
        return manufactureMapper.toDto(manufacture);
    }

    public String deleteManufacture(UUID id) {
        try {
            Manufacture manufacture = manufactureRepository.findById(id).orElseThrow(() -> new RuntimeException("Manufacture not found"));
            manufactureRepository.delete(manufacture);
            return "Delete manufacture successfully";
        } catch (Exception e) {
            return "Delete manufacture failed: " + e.getMessage();
        }

    }


}
