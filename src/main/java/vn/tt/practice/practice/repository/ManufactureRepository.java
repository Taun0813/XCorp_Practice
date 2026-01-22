package vn.tt.practice.practice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import vn.tt.practice.practice.model.Manufacture;

import javax.swing.text.html.Option;
import java.util.Optional;
import java.util.UUID;

public interface ManufactureRepository extends JpaRepository<Manufacture, UUID>, QuerydslPredicateExecutor<Manufacture> {
    boolean existsByName(String name);

    @Query("SELECT m.name FROM Manufacture m WHERE m.id = :id")
    String findNamebyId(UUID id);
}
