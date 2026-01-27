package vn.tt.practice.practice.repository;

import com.querydsl.core.types.Predicate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;
import vn.tt.practice.practice.dto.CarFilter;
import vn.tt.practice.practice.dto.CarResponse;
import vn.tt.practice.practice.model.Car;

import java.util.UUID;

@Repository
public interface CarRepository extends JpaRepository<Car, UUID>, QuerydslPredicateExecutor<Car>{
    @EntityGraph(attributePaths = "manufacture")
    Page<Car> findAll(Pageable pageable);

    @EntityGraph(attributePaths = "manufacture")
    Page<Car> findAll(Predicate predicate, Pageable pageable);

}
