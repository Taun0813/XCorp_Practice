package vn.tt.practice.practice.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.tt.practice.practice.dto.CarResponse;
import vn.tt.practice.practice.model.Car;

import java.util.UUID;

@Repository
public interface CarRepository extends JpaRepository<Car, UUID>{
}
